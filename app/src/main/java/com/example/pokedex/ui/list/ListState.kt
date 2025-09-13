package com.example.pokedex.ui.list

data class ListState(
    val visiblePrev: Boolean = false,
    val visibleNext: Boolean = false,
    val isLoading: Boolean = false,
    val offset: Int = 0,
    val limit: Int = 20
)