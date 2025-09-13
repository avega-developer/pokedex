package com.example.pokedex.domain.mappers

import com.example.pokedex.data.remote.dto.DetailDto
import com.example.pokedex.data.remote.dto.ListDto
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.model.PokemonList
import com.example.pokedex.domain.model.PokemonSummary
import com.example.pokedex.domain.model.Stat

fun ListDto.toPokemonList(): PokemonList {
    return PokemonList(
        nextPageUrl = this.next,
        previousPageUrl = this.previous,
        pokemons = this.results.map { it.toPokemonSummary() }
    )
}

fun ListDto.Result.toPokemonSummary(): PokemonSummary {
    return PokemonSummary(
        name = this.name,
        url = this.url,
        details = null
    )
}

fun DetailDto.toPokemonDetail(): PokemonDetail {
    return PokemonDetail(
        id = this.id,
        height = this.height,
        weight = this.weight,
        types = this.types.map { it.type.name },
        abilities = this.abilities.map { it.ability.name },
        stats = this.stats.map { stat ->
            Stat(
                name = stat.stat.name,
                value = stat.baseStat
            )
        },
        sprite = this.sprites.frontDefault
    )
}