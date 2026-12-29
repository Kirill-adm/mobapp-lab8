package com.example.marsphotos.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.marsphotos.data.MarsPhotosRepository
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

class MarsViewModel(private val repository: MarsPhotosRepository) : ViewModel() {

    var marsUiState: MarsUiState by mutableStateOf(MarsUiState.Loading)
        private set

    init {
        getMarsPhotos()
    }

    fun getMarsPhotos() {
        marsUiState = MarsUiState.Loading
        viewModelScope.launch {
            marsUiState = try {
                MarsUiState.Success(repository.getMarsPhotos())
            } catch (e: IOException) {
                MarsUiState.Error("Не удалось загрузить фото. Проверьте интернет и попробуйте ещё раз.")
            } catch (e: HttpException) {
                MarsUiState.Error("Сервер ответил ошибкой ${e.code()}.")
            }
        }
    }
}

class MarsViewModelFactory(
    private val repository: MarsPhotosRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(MarsViewModel::class.java))
        return MarsViewModel(repository) as T
    }
}
