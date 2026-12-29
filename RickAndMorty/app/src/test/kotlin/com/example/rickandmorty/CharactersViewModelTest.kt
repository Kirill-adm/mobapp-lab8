package com.example.rickandmorty

import com.example.rickandmorty.data.network.CharacterPage
import com.example.rickandmorty.data.network.PageInfo
import com.example.rickandmorty.rules.TestDispatcherRule
import com.example.rickandmorty.ui.characters.CharactersViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class CharactersViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private val firstPage = CharacterPage(
        info = PageInfo(count = 4, pages = 2, next = "https://rickandmortyapi.com/api/character?page=2"),
        results = listOf(character(1), character(2))
    )
    private val secondPage = CharacterPage(
        info = PageInfo(count = 4, pages = 2, next = null),
        results = listOf(character(3), character(4))
    )

    @Test
    fun charactersViewModel_created_loadsFirstPage() {
        val repository = FakeCharacterRepository(pages = listOf(firstPage, secondPage))

        val viewModel = CharactersViewModel(repository)

        assertEquals(listOf(1, 2), viewModel.uiState.value.characters.map { it.id })
        assertFalse(viewModel.uiState.value.isInitialLoading)
        assertEquals(listOf(1), repository.requestedPages)
    }

    @Test
    fun charactersViewModel_loadNextPage_appendsCharacters() {
        val repository = FakeCharacterRepository(pages = listOf(firstPage, secondPage))
        val viewModel = CharactersViewModel(repository)

        viewModel.loadNextPage()

        assertEquals(listOf(1, 2, 3, 4), viewModel.uiState.value.characters.map { it.id })
        assertEquals(listOf(1, 2), repository.requestedPages)
    }

    @Test
    fun charactersViewModel_lastPage_setsEndReached() {
        val repository = FakeCharacterRepository(pages = listOf(firstPage, secondPage))
        val viewModel = CharactersViewModel(repository)

        viewModel.loadNextPage()
        viewModel.loadNextPage()

        assertTrue(viewModel.uiState.value.endReached)
        assertEquals(listOf(1, 2), repository.requestedPages)
    }

    @Test
    fun charactersViewModel_networkError_setsMessage() {
        val repository = FakeCharacterRepository(
            pages = listOf(firstPage),
            failCharacters = true
        )

        val viewModel = CharactersViewModel(repository)

        assertNotNull(viewModel.uiState.value.errorMessage)
        assertTrue(viewModel.uiState.value.characters.isEmpty())
    }

    @Test
    fun charactersViewModel_retryAfterError_loadsFirstPage() {
        val repository = FakeCharacterRepository(
            pages = listOf(firstPage),
            failCharacters = true
        )
        val viewModel = CharactersViewModel(repository)

        repository.failCharacters = false
        viewModel.retry()

        assertEquals(listOf(1, 2), viewModel.uiState.value.characters.map { it.id })
    }
}
