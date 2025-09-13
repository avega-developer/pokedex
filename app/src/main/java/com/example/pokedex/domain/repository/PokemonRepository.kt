package com.example.pokedex.domain.repository

import com.example.pokedex.data.remote.dto.DetailDto
import com.example.pokedex.data.remote.dto.ListDto
import retrofit2.Response

interface PokemonRepository {
    suspend fun getPokemonList(offset: Int, limit: Int): Response<ListDto>
    suspend fun getPokemonDetail(name: String): Response<DetailDto>
}