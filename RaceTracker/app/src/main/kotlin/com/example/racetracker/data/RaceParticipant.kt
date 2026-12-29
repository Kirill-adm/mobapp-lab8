package com.example.racetracker.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

/**
 * Участник гонки.
 *
 * Прогресс хранится как состояние Compose: интерфейс сам перерисовывается,
 * когда значение меняется. Сеттер закрыт, чтобы снаружи нельзя было
 * перескочить сразу на финиш.
 */
class RaceParticipant(
    val name: String,
    val maxProgress: Int = 100,
    val progressDelayMillis: Long = 500L,
    private val progressIncrement: Int = 1,
    private val initialProgress: Int = 0
) {
    var currentProgress by mutableIntStateOf(initialProgress)
        private set

    /** Имитирует забег: прибавляет прогресс, пока не достигнут максимум. */
    suspend fun run() {
        while (currentProgress < maxProgress) {
            delay(progressDelayMillis)
            currentProgress = (currentProgress + progressIncrement).coerceAtMost(maxProgress)
        }
    }

    /** Возвращает участника на старт. */
    fun reset() {
        currentProgress = initialProgress
    }
}
