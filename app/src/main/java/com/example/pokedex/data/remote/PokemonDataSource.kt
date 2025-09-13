package com.example.pokedex.data.remote

import javax.inject.Inject

class PokemonDataSource @Inject constructor(private val apiService: ApiService) {

    suspend fun getPokemonList(offset: Int, limit: Int) = apiService.getPokemonList(offset, limit)

    suspend fun getPokemonDetail(name: String) = apiService.getPokemonDetail(name)
}