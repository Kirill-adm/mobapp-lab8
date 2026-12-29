package com.example.rickandmorty

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

/**
 * Проверки контрольного приложения на устройстве.
 *
 * Запрос идёт на настоящий сервер, поэтому тест ждёт появления данных
 * до 30 секунд: на эмуляторе первый ответ бывает медленным.
 */
class CharactersUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun charactersScreen_firstPageLoaded_showsRick() {
        composeRule.waitUntil(timeoutMillis = 30_000) {
            composeRule.onAllNodesWithText("Rick Sanchez").fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithText("Rick Sanchez").assertExists()
    }

    @Test
    fun charactersScreen_clickCharacter_opensDetailsWithEpisodes() {
        composeRule.waitUntil(timeoutMillis = 30_000) {
            composeRule.onAllNodesWithText("Rick Sanchez").fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithText("Rick Sanchez").performClick()

        composeRule.waitUntil(timeoutMillis = 20_000) {
            composeRule.onAllNodesWithText("Серии").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Происхождение", substring = true).assertExists()
    }
}
