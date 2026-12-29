package com.example.marsphotos

import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.rules.TestDispatcherRule
import com.example.marsphotos.ui.MarsUiState
import com.example.marsphotos.ui.MarsViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class MarsViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private val photos = listOf(
        MarsPhoto(id = "1", imgSrcUrl = "https://example.com/1.jpg"),
        MarsPhoto(id = "2", imgSrcUrl = "https://example.com/2.jpg")
    )

    @Test
    fun marsViewModel_loadSuccess_stateContainsPhotos() {
        val viewModel = MarsViewModel(FakeMarsPhotosRepository(photos))

        assertEquals(MarsUiState.Success(photos), viewModel.marsUiState)
    }

    @Test
    fun marsViewModel_loadError_stateIsError() {
        val viewModel = MarsViewModel(FakeMarsPhotosRepository(failTimes = 1))

        assertTrue(viewModel.marsUiState is MarsUiState.Error)
    }

    @Test
    fun marsViewModel_retryAfterError_stateBecomesSuccess() {
        val viewModel = MarsViewModel(FakeMarsPhotosRepository(photos, failTimes = 1))
        assertTrue(viewModel.marsUiState is MarsUiState.Error)

        viewModel.getMarsPhotos()

        assertEquals(MarsUiState.Success(photos), viewModel.marsUiState)
    }
}
