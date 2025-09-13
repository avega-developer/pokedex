package com.example.pokedex.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.domain.mappers.toPokemonDetail
import com.example.pokedex.domain.mappers.toPokemonList
import com.example.pokedex.domain.model.PokemonList
import com.example.pokedex.domain.model.PokemonSummary
import com.example.pokedex.domain.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(
    private val pokemonRepository: PokemonRepository
) : ViewModel() {

    private var _selectedPokemon = MutableLiveData<PokemonSummary?>()
    val selectedPokemon: LiveData<PokemonSummary?> = _selectedPokemon

    private var _pokemonList = MutableLiveData<PokemonList>()
    val pokemonList: LiveData<PokemonList> = _pokemonList

    private var _viewState = MutableStateFlow(ListState())
    val viewState = _viewState.asStateFlow()

    init {
        getPokemonList()
    }

    private fun getPokemonList() {
        viewModelScope.launch {

            _viewState.update {
                it.copy(
                    isLoading = true,
                    visiblePrev = false,
                    visibleNext = false
                )
            }

            val response =
                pokemonRepository.getPokemonList(_viewState.value.offset, _viewState.value.limit)
            if (response.isSuccessful) {

                _pokemonList.value = response.body()?.toPokemonList()

                val updatedList = _pokemonList.value?.copy(
                    pokemons = _pokemonList.value?.pokemons?.map { pokemon ->
                        val detailResponse = pokemonRepository.getPokemonDetail(pokemon.name)
                        val details = if (detailResponse.isSuccessful) {
                            detailResponse.body()?.toPokemonDetail()
                        } else null

                        pokemon.copy(details = details)
                    } ?: emptyList()
                )

                _pokemonList.value = updatedList ?: PokemonList(null, null, emptyList())

                val prev = _pokemonList.value?.previousPageUrl != null
                val next = _pokemonList.value?.nextPageUrl != null
                _viewState.update {
                    it.copy(
                        isLoading = false,
                        visiblePrev = prev,
                        visibleNext = next
                    )
                }
            }
        }
    }

    fun setSelectPokemon(name: String) {
        _pokemonList.value?.pokemons?.forEach { pokemon ->
            if (pokemon.name == name) {
                _selectedPokemon.value = pokemon
                return
            }
        }
    }

    fun removeSelectedPokemon() {
        _selectedPokemon.value = null
    }

    fun prevPage() {
        val prevOffset = maxOf(0, _viewState.value.offset - _viewState.value.limit)
        if (_viewState.value.offset > 0) {
            _viewState.update { it.copy(offset = prevOffset) }
            getPokemonList()
        }
    }

    fun nextPage() {
        val nextOffset = _viewState.value.offset + _viewState.value.limit
        if (_viewState.value.visibleNext && _pokemonList.value?.nextPageUrl != null) {
            _viewState.update { it.copy(offset = nextOffset) }
            getPokemonList()
        }
    }
}