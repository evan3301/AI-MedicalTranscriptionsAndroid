package com.example.transcriptiveai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                DemoScreen(app = application)
            }
        }
    }
}

@Composable
fun DemoScreen(app: android.app.Application) {
    // No lifecycle-viewmodel-compose dependency needed
    val vm = remember { DemoViewModel(app) }

    var ui by remember { mutableStateOf(vm.state) }

    // simple state refresh loop
    LaunchedEffect(Unit) {
        while (true) {
            ui = vm.state
            delay(100)
        }
    }

    val scroll = rememberScrollState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(scroll),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("TranscriptiveAI Demo", style = MaterialTheme.typography.headlineSmall)

            Text("Pick model tier", style = MaterialTheme.typography.titleMedium)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ModelTierButton(
                    label = "Instant",
                    selected = ui.selectedTier == ModelTier.INSTANT,
                    onClick = { vm.selectTier(ModelTier.INSTANT) }
                )
                ModelTierButton(
                    label = "Standard",
                    selected = ui.selectedTier == ModelTier.STANDARD,
                    onClick = { vm.selectTier(ModelTier.STANDARD) }
                )
                ModelTierButton(
                    label = "Thinking",
                    selected = ui.selectedTier == ModelTier.THINKING,
                    onClick = { vm.selectTier(ModelTier.THINKING) }
                )
            }

            Button(
                onClick = { vm.runDemoUploadTrainAndDiagnose() },
                enabled = !ui.isRunning,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (ui.isRunning) "Running..." else "Upload train.csv → Train → Diagnose")
            }

            if (ui.statusLine.isNotBlank()) {
                Text("Status: ${ui.statusLine}")
            }

            ui.error?.let {
                Text("Error: $it", color = MaterialTheme.colorScheme.error)
            }

            HorizontalDivider()

            Text("Training", style = MaterialTheme.typography.titleMedium)
            Text("Run ID: ${ui.trainRunId ?: "-"}")
            Text("Final status: ${ui.trainFinalStatus ?: "-"}")
            ui.trainMetricsPretty?.takeIf { it.isNotBlank() }?.let {
                Text("Metrics:")
                Text(it)
            }

            HorizontalDivider()

            Text("Diagnosis Output", style = MaterialTheme.typography.titleMedium)
            Text("Prediction: ${ui.notePrediction ?: "-"}")
            Text("Confidence: ${ui.noteConfidence ?: "-"}")
            ui.noteSoap?.takeIf { it.isNotBlank() }?.let {
                Text("SOAP Summary:")
                Text(it)
            }
        }
    }
}

@Composable
fun ModelTierButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    if (selected) {
        Button(onClick = onClick) { Text(label) }
    } else {
        OutlinedButton(onClick = onClick) { Text(label) }
    }
}

