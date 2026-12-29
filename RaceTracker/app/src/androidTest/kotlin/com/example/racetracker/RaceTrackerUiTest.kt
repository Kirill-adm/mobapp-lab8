package com.example.racetracker

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

/**
 * Проверки интерфейса гонки на устройстве.
 *
 * Прогресс обновляется по таймеру, поэтому для проверки «гонка идёт»
 * достаточно дождаться смены подписи кнопки, а не конкретного процента.
 */
class RaceTrackerUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun raceTracker_initialState_showsStartButtonAndZeroProgress() {
        composeRule.onNodeWithText("Старт").assertExists()
        composeRule.onAllNodesWithText("0%").assertCountEquals(2)
    }

    @Test
    fun raceTracker_startButton_startsRaceAndBecomesPause() {
        composeRule.onNodeWithText("Старт").performClick()

        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Пауза").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Пауза").assertExists()
    }

    @Test
    fun raceTracker_resetButton_returnsBothRunnersToStart() {
        composeRule.onNodeWithText("Старт").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Пауза").fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithText("Сброс").performClick()

        composeRule.onNodeWithText("Старт").assertExists()
        composeRule.onAllNodesWithText("0%").assertCountEquals(2)
    }
}
