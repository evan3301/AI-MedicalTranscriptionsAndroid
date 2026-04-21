package com.example.transcriptiveai.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.graphics.Color
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppRadius
import com.example.transcriptiveai.design.AppSpacing

private data class SoapParts(
    val assessment: String? = null,
    val medications: String? = null,
    val plan: String? = null,
    val extraLines: List<String> = emptyList()
)

@Composable
fun SoapSummaryCard(
    soapText: String?,
    modifier: Modifier = Modifier
) {
    val parts = parseSoapSummary(soapText)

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
                text = "SOAP Summary",
                style = MaterialTheme.typography.titleMedium,
                color = AppColors.TextSecondary
            )

            SoapField(
                label = "Assessment",
                value = parts.assessment ?: "—"
            )

            HorizontalDivider(color = AppColors.Border)

            SoapField(
                label = "Medications",
                value = parts.medications ?: "—"
            )

            HorizontalDivider(color = AppColors.Border)

            SoapField(
                label = "Plan",
                value = parts.plan ?: "—"
            )

            if (parts.extraLines.isNotEmpty()) {
                HorizontalDivider(color = AppColors.Border)

                Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                    Text(
                        text = "Additional Notes",
                        style = MaterialTheme.typography.titleSmall,
                        color = AppColors.TextPrimary
                    )

                    parts.extraLines.forEach { line ->
                        Text(
                            text = line,
                            style = MaterialTheme.typography.bodyMedium,
                            color = AppColors.TextSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SoapField(
    label: String,
    value: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = AppColors.TextPrimary
            )

            Text(
                text = "SOAP",
                style = MaterialTheme.typography.bodySmall,
                color = AppColors.Accent,
                modifier = Modifier
                    .background(
                        color = AppColors.AccentSoft,
                        shape = RoundedCornerShape(AppRadius.sm)
                    )
                    .padding(
                        horizontal = AppSpacing.sm,
                        vertical = AppSpacing.xs
                    )
            )
        }

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = AppColors.TextPrimary
        )
    }
}

private fun parseSoapSummary(raw: String?): SoapParts {
    if (raw.isNullOrBlank()) return SoapParts()

    val cleanedLines = raw
        .lines()
        .map { it.trim() }
        .filter { it.isNotBlank() }
        .filterNot { it.equals("=== SOAP Summary ===", ignoreCase = true) }

    var assessment: String? = null
    var medications: String? = null
    var plan: String? = null
    val extras = mutableListOf<String>()

    for (line in cleanedLines) {
        when {
            line.startsWith("Assessment (Dx):", ignoreCase = true) -> {
                assessment = line.substringAfter(":").trim().ifBlank { "—" }
            }
            line.startsWith("Medications:", ignoreCase = true) -> {
                medications = line.substringAfter(":").trim().ifBlank { "—" }
            }
            line.startsWith("Plan:", ignoreCase = true) -> {
                plan = line.substringAfter(":").trim().ifBlank { "—" }
            }
            else -> {
                extras += line
            }
        }
    }

    return SoapParts(
        assessment = assessment,
        medications = medications,
        plan = plan,
        extraLines = extras
    )
}