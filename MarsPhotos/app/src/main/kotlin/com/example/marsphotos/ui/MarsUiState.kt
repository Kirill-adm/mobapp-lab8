package com.example.marsphotos.ui

import com.example.marsphotos.model.MarsPhoto

sealed interface MarsUiState {
    data object Loading : MarsUiState
    data class Success(val photos: List<MarsPhoto>) : MarsUiState
    data class Error(val message: String) : MarsUiState
}
