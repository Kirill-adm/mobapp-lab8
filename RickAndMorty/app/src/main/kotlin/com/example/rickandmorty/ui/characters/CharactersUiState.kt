package com.example.rickandmorty.ui.characters

import com.example.rickandmorty.data.network.Character

data class CharactersUiState(
    val characters: List<Character> = emptyList(),
    val isInitialLoading: Boolean = true,
    val isLoadingMore: Boolean = false,
    val errorMessage: String? = null,
    val endReached: Boolean = false
)
