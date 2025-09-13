package com.example.pokedex.data.repository

import com.example.pokedex.data.remote.PokemonDataSource
import com.example.pokedex.data.remote.dto.DetailDto
import com.example.pokedex.data.remote.dto.ListDto
import com.example.pokedex.domain.repository.PokemonRepository
import retrofit2.Response
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val pokemonDataSource: PokemonDataSource
) : PokemonRepository {

    override suspend fun getPokemonList(offset: Int, limit: Int): Response<ListDto> {
        return pokemonDataSource.getPokemonList(offset, limit)

    }

    override suspend fun getPokemonDetail(name: String): Response<DetailDto> {
        return pokemonDataSource.getPokemonDetail(name)
    }
}