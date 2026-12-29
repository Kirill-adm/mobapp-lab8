package com.example.rickandmorty.ui.details

import com.example.rickandmorty.data.network.Character
import com.example.rickandmorty.data.network.Episode

sealed interface CharacterDetailsUiState {
    data object Loading : CharacterDetailsUiState
    data class Success(
        val character: Character,
        val episodes: List<Episode>
    ) : CharacterDetailsUiState
    data class Error(val message: String) : CharacterDetailsUiState
}
