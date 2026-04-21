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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppRadius
import com.example.transcriptiveai.design.AppSpacing

@Composable
fun StatusCard(
    statusLine: String,
    isRunning: Boolean,
    error: String?,
    modifier: Modifier = Modifier
) {
    val badgeText = when {
        error != null -> "Error"
        isRunning -> "Running"
        statusLine.equals("Done.", ignoreCase = true) -> "Complete"
        else -> "Ready"
    }

    val badgeColor = when {
        error != null -> AppColors.Error
        isRunning -> AppColors.Warning
        statusLine.equals("Done.", ignoreCase = true) -> AppColors.Success
        else -> AppColors.Accent
    }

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Pipeline Status",
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.TextPrimary
                )

                Text(
                    text = badgeText,
                    color = Color.White,
                    modifier = Modifier
                        .background(
                            color = badgeColor,
                            shape = RoundedCornerShape(AppRadius.sm)
                        )
                        .padding(horizontal = AppSpacing.sm, vertical = AppSpacing.xs)
                )
            }

            if (statusLine.isNotBlank()) {
                Text(
                    text = statusLine,
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppColors.TextSecondary
                )
            }

            if (isRunning) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = AppColors.Accent,
                    trackColor = AppColors.SurfaceSecondary
                )
            }

            error?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.Error
                )
            }
        }
    }
}