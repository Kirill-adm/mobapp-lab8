package com.example.rickandmorty

import com.example.rickandmorty.rules.TestDispatcherRule
import com.example.rickandmorty.ui.details.CharacterDetailsUiState
import com.example.rickandmorty.ui.details.CharacterDetailsViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class CharacterDetailsViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private val rick = character(
        id = 1,
        name = "Rick Sanchez",
        episodeUrls = listOf(
            "https://rickandmortyapi.com/api/episode/1",
            "https://rickandmortyapi.com/api/episode/2"
        )
    )

    @Test
    fun detailsViewModel_loadSuccess_containsCharacterAndEpisodes() {
        val repository = FakeCharacterRepository(
            details = mapOf(1 to rick),
            episodes = listOf(episode(1), episode(2))
        )

        val viewModel = CharacterDetailsViewModel(characterId = 1, repository = repository)

        val state = viewModel.uiState.value
        assertTrue(state is CharacterDetailsUiState.Success)
        state as CharacterDetailsUiState.Success
        assertEquals("Rick Sanchez", state.character.name)
        assertEquals(2, state.episodes.size)
    }

    @Test
    fun detailsViewModel_networkError_stateIsError() {
        val repository = FakeCharacterRepository(
            details = mapOf(1 to rick),
            failDetails = true
        )

        val viewModel = CharacterDetailsViewModel(characterId = 1, repository = repository)

        assertTrue(viewModel.uiState.value is CharacterDetailsUiState.Error)
    }
}
