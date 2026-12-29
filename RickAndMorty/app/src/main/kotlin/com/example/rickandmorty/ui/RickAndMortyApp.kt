package com.example.rickandmorty.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmorty.RickAndMortyApplication
import com.example.rickandmorty.ui.characters.CharactersViewModel
import com.example.rickandmorty.ui.characters.CharactersViewModelFactory
import com.example.rickandmorty.ui.details.CharacterDetailsViewModel
import com.example.rickandmorty.ui.details.CharacterDetailsViewModelFactory

private const val CHARACTERS_ROUTE = "characters"
private const val DETAILS_ROUTE = "character/{characterId}"

@Composable
fun RickAndMortyApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = CHARACTERS_ROUTE) {
        composable(CHARACTERS_ROUTE) {
            val repository = LocalContext.current.repository()
            val viewModel: CharactersViewModel = viewModel(
                factory = CharactersViewModelFactory(repository)
            )
            val uiState by viewModel.uiState.collectAsState()

            CharactersScreen(
                uiState = uiState,
                onCharacterClick = { id -> navController.navigate("character/$id") },
                onRetry = viewModel::retry,
                onLoadMore = viewModel::loadNextPage
            )
        }

        composable(
            route = DETAILS_ROUTE,
            arguments = listOf(navArgument("characterId") { type = NavType.IntType })
        ) { entry ->
            val characterId = entry.arguments?.getInt("characterId") ?: 0
            val repository = LocalContext.current.repository()
            val viewModel: CharacterDetailsViewModel = viewModel(
                key = "character-$characterId",
                factory = CharacterDetailsViewModelFactory(characterId, repository)
            )
            val uiState by viewModel.uiState.collectAsState()

            CharacterDetailsScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onRetry = viewModel::load
            )
        }
    }
}

/** Достаёт репозиторий из контейнера приложения. */
private fun android.content.Context.repository() =
    (applicationContext as RickAndMortyApplication).container.characterRepository
