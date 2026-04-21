package com.example.transcriptiveai.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppRadius
import com.example.transcriptiveai.design.AppSpacing

@Composable
fun SoapSummaryCard(
    patientOverview: String?,
    medications: String?,
    plan: String?,
    subjective: String?,
    objective: String?,
    assessment: String?,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppRadius.xl),
        colors = CardDefaults.cardColors(containerColor = AppColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = AppSpacing.xs)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.md)
        ) {
            Text(
                text = "Clinical Summary",
                style = MaterialTheme.typography.titleMedium,
                color = AppColors.TextSecondary
            )

            SummarySection(
                title = "Patient Overview",
                body = patientOverview ?: "Not clearly stated"
            )

            HorizontalDivider()

            SummarySection(
                title = "Medications",
                body = medications ?: "Not clearly stated"
            )

            HorizontalDivider()

            SummarySection(
                title = "Plan",
                body = plan ?: "Not clearly stated"
            )

            HorizontalDivider()

            Text(
                text = "Additional Notes",
                style = MaterialTheme.typography.titleSmall,
                color = AppColors.TextPrimary
            )

            Text(
                text = "Subjective: ${subjective ?: "Not clearly stated"}",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.TextSecondary
            )

            Text(
                text = "Objective: ${objective ?: "Not clearly stated"}",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.TextSecondary
            )

            Text(
                text = "Assessment: ${assessment ?: "Not clearly stated"}",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.TextSecondary
            )
        }
    }
}

@Composable
private fun SummarySection(
    title: String,
    body: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.xs)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = AppColors.TextPrimary
        )
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.TextSecondary
        )
    }
}