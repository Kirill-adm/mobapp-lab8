package com.example.rickandmorty.ui.characters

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

class CharactersViewModel(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharactersUiState())
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    private var nextPage = 1
    private var isLoading = false

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        val state = _uiState.value
        if (isLoading || state.endReached) return

        isLoading = true
        val initial = state.characters.isEmpty()
        _uiState.value = state.copy(
            isInitialLoading = initial,
            isLoadingMore = !initial,
            errorMessage = null
        )

        viewModelScope.launch {
            try {
                val page = repository.getCharacters(nextPage)
                nextPage += 1
                _uiState.value = _uiState.value.copy(
                    characters = _uiState.value.characters + page.results,
                    isInitialLoading = false,
                    isLoadingMore = false,
                    endReached = page.info.next == null
                )
            } catch (e: IOException) {
                _uiState.value = _uiState.value.copy(
                    isInitialLoading = false,
                    isLoadingMore = false,
                    errorMessage = "Не удалось загрузить персонажей. Проверьте интернет."
                )
            } catch (e: HttpException) {
                _uiState.value = _uiState.value.copy(
                    isInitialLoading = false,
                    isLoadingMore = false,
                    errorMessage = "Сервер ответил ошибкой ${e.code()}."
                )
            } finally {
                isLoading = false
            }
        }
    }

    fun retry() {
        loadNextPage()
    }
}

class CharactersViewModelFactory(
    private val repository: CharacterRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(CharactersViewModel::class.java))
        return CharactersViewModel(repository) as T
    }
}
