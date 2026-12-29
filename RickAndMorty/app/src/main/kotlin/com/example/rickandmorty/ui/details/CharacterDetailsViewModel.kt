package com.example.rickandmorty.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

class CharacterDetailsViewModel(
    private val characterId: Int,
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<CharacterDetailsUiState>(CharacterDetailsUiState.Loading)
    val uiState: StateFlow<CharacterDetailsUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        _uiState.value = CharacterDetailsUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                val character = repository.getCharacter(characterId)
                CharacterDetailsUiState.Success(
                    character = character,
                    episodes = repository.getEpisodes(character)
                )
            } catch (e: IOException) {
                CharacterDetailsUiState.Error("Нет связи с сервером.")
            } catch (e: HttpException) {
                CharacterDetailsUiState.Error("Сервер ответил ошибкой ${e.code()}.")
            }
        }
    }
}

class CharacterDetailsViewModelFactory(
    private val characterId: Int,
    private val repository: CharacterRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(CharacterDetailsViewModel::class.java))
        return CharacterDetailsViewModel(characterId, repository) as T
    }
}
