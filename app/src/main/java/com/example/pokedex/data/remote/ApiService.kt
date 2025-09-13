package com.example.pokedex.data.remote

import com.example.pokedex.data.remote.dto.DetailDto
import com.example.pokedex.data.remote.dto.ListDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("pokemon/")
    suspend fun getPokemonList(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): Response<ListDto>


    @GET("pokemon/{name}")
    suspend fun getPokemonDetail(@Path("name") name: String): Response<DetailDto>

}