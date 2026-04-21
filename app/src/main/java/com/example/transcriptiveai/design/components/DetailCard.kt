package com.example.transcriptiveai.design.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppRadius
import com.example.transcriptiveai.design.AppSpacing

@Composable
fun DetailCard(
    runId: String?,
    finalStatus: String?,
    metrics: String?,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppRadius.lg),
        colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)
        ) {
            Text(
                text = "Technical Details",
                style = MaterialTheme.typography.titleMedium,
                color = AppColors.TextPrimary
            )

            Text(
                text = "Available for class demonstration, hidden by default.",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.TextSecondary
            )

            OutlinedButton(onClick = { expanded = !expanded }) {
                Text(if (expanded) "Hide Details" else "Show Details")
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                    Text(
                        text = "Run ID: ${runId ?: "-"}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AppColors.TextPrimary
                    )

                    Text(
                        text = "Final status: ${finalStatus ?: "-"}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AppColors.TextPrimary
                    )

                    metrics?.takeIf { it.isNotBlank() }?.let {
                        Text(
                            text = "Metrics",
                            style = MaterialTheme.typography.titleSmall,
                            color = AppColors.TextPrimary
                        )
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodySmall,
                            color = AppColors.TextTertiary
                        )
                    }
                }
            }
        }
    }
}