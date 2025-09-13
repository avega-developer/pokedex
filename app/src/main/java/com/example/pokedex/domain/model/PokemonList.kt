package com.example.pokedex.domain.model

data class PokemonList(
    val nextPageUrl: String?,
    val previousPageUrl: String?,
    val pokemons: List<PokemonSummary>
)

data class PokemonSummary(
    val name: String,
    val url: String,
    var details: PokemonDetail?
)

data class PokemonDetail(
    val id: Int,
    val height: Int,
    val weight: Int,
    val types: List<String>,
    val abilities: List<String>,
    val stats: List<Stat>,
    val sprite: String
)

data class Stat(
    val name: String,
    val value: Int
)
