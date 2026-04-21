package com.example.transcriptiveai.feature.demo

import android.app.Application
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppSpacing
import com.example.transcriptiveai.design.components.DetailCard
import com.example.transcriptiveai.design.components.PrimaryActionCard
import com.example.transcriptiveai.design.components.ResultCard
import com.example.transcriptiveai.design.components.SectionHeader
import com.example.transcriptiveai.design.components.SoapSummaryCard
import com.example.transcriptiveai.design.components.StatusCard
import com.example.transcriptiveai.design.components.TierSelector
import kotlinx.coroutines.delay

@Composable
fun DemoScreen(app: Application) {
    val vm = remember { DemoViewModel(app) }

    var ui by remember { mutableStateOf(vm.state) }

    LaunchedEffect(Unit) {
        while (true) {
            ui = vm.state
            delay(100)
        }
    }

    val scroll = rememberScrollState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AppColors.Background
    ) {
        Column(
            modifier = Modifier
                .padding(AppSpacing.lg)
                .verticalScroll(scroll),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.lg)
        ) {
            SectionHeader(
                title = "TranscriptiveAI",
                subtitle = "Choose a model tier, run the pipeline, and view a polished diagnostic summary."
            )

            TierSelector(
                selectedTier = ui.selectedTier,
                onTierSelected = { vm.selectTier(it) }
            )

            PrimaryActionCard(
                isRunning = ui.isRunning,
                onClick = { vm.runDemoUploadTrainAndDiagnose() }
            )

            StatusCard(
                statusLine = ui.statusLine,
                isRunning = ui.isRunning,
                error = ui.error
            )

            ResultCard(
                prediction = ui.notePrediction,
                confidence = ui.noteConfidence,
                modelLabel = ui.selectedTier.display
            )

            SoapSummaryCard(
                patientOverview = ui.patientOverview,
                medications = ui.soapMedications,
                plan = ui.soapPlan,
                subjective = ui.additionalSubjective,
                objective = ui.additionalObjective,
                assessment = ui.additionalAssessment
            )

            DetailCard(
                runId = ui.trainRunId,
                finalStatus = ui.trainFinalStatus,
                metrics = ui.trainMetricsPretty
            )
        }
    }
}