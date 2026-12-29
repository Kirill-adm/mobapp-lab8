package com.example.racetracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RaceTrackerApp(viewModel: RaceViewModel = viewModel()) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Гонка") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            Text(
                text = "Гонка на корутинах",
                style = MaterialTheme.typography.headlineSmall
            )

            RaceLane(name = viewModel.playerOne.name, progress = viewModel.playerOne.currentProgress)
            RaceLane(name = viewModel.playerTwo.name, progress = viewModel.playerTwo.currentProgress)

            if (viewModel.isFinished) {
                Text(
                    text = "Финиш!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = viewModel::toggleRace,
                    enabled = !viewModel.isFinished
                ) {
                    Text(if (viewModel.isRunning) "Пауза" else "Старт")
                }
                OutlinedButton(onClick = viewModel::reset) {
                    Text("Сброс")
                }
            }
        }
    }
}

@Composable
private fun RaceLane(name: String, progress: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = name, style = MaterialTheme.typography.titleMedium)
            Text(text = "$progress%", style = MaterialTheme.typography.titleMedium)
        }
        LinearProgressIndicator(
            progress = { progress / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .clip(RoundedCornerShape(7.dp))
        )
    }
}
