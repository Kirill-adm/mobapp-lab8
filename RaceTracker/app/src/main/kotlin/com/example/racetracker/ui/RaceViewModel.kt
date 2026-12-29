package com.example.racetracker.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.racetracker.data.RaceParticipant
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

class RaceViewModel : ViewModel() {

    val playerOne = RaceParticipant(name = "Игрок 1", progressDelayMillis = 120L)
    val playerTwo = RaceParticipant(name = "Игрок 2", progressDelayMillis = 90L)

    var isRunning by mutableStateOf(false)
        private set

    var isFinished by mutableStateOf(false)
        private set

    private var raceJob: Job? = null

    /** Запускает гонку или ставит её на паузу. */
    fun toggleRace() {
        if (isRunning) pause() else start()
    }

    private fun start() {
        isRunning = true
        isFinished = false
        raceJob = viewModelScope.launch {
            // Оба участника бегут параллельно, гонка заканчивается,
            // когда последний дошёл до максимума.
            coroutineScope {
                launch { playerOne.run() }
                launch { playerTwo.run() }
            }
            isRunning = false
            isFinished = true
        }
    }

    private fun pause() {
        raceJob?.cancel()
        isRunning = false
    }

    fun reset() {
        raceJob?.cancel()
        playerOne.reset()
        playerTwo.reset()
        isRunning = false
        isFinished = false
    }
}
