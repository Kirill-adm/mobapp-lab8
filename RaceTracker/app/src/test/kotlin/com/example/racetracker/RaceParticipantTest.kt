package com.example.racetracker

import com.example.racetracker.data.RaceParticipant
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RaceParticipantTest {

    private val raceParticipant = RaceParticipant(
        name = "Тестовый игрок",
        maxProgress = 100,
        progressDelayMillis = 500L,
        progressIncrement = 1,
        initialProgress = 0
    )

    @Test
    fun raceParticipant_RaceStarted_ProgressUpdated() = runTest {
        val expectedProgress = 1

        launch { raceParticipant.run() }
        advanceTimeBy(raceParticipant.progressDelayMillis)
        runCurrent()

        assertEquals(expectedProgress, raceParticipant.currentProgress)
    }

    @Test
    fun raceParticipant_RaceFinished_ProgressEqualsMax() = runTest {
        launch { raceParticipant.run() }
        advanceTimeBy(raceParticipant.progressDelayMillis * raceParticipant.maxProgress)
        runCurrent()

        assertEquals(raceParticipant.maxProgress, raceParticipant.currentProgress)
    }

    @Test
    fun raceParticipant_Reset_ProgressBackToInitial() = runTest {
        launch { raceParticipant.run() }
        advanceTimeBy(raceParticipant.progressDelayMillis * 3)
        runCurrent()

        raceParticipant.reset()

        assertEquals(0, raceParticipant.currentProgress)
    }

    @Test
    fun raceParticipant_InitialProgress_UsedAsStartValue() {
        val participant = RaceParticipant(name = "Второй", initialProgress = 25)

        assertEquals(25, participant.currentProgress)
    }
}
