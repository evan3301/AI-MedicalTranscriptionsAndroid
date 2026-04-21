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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppRadius
import com.example.transcriptiveai.design.AppSpacing

@Composable
fun ResultCard(
    prediction: String?,
    confidence: String?,
    modelLabel: String,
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
            verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Diagnosis",
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.TextSecondary
                )

                Text(
                    text = modelLabel,
                    color = AppColors.Accent,
                    modifier = Modifier
                        .background(
                            color = AppColors.AccentSoft,
                            shape = RoundedCornerShape(AppRadius.sm)
                        )
                        .padding(horizontal = AppSpacing.sm, vertical = AppSpacing.xs)
                )
            }

            Text(
                text = prediction ?: "No prediction yet",
                style = MaterialTheme.typography.headlineMedium,
                color = AppColors.TextPrimary
            )

            Text(
                text = "Confidence: ${confidence ?: "-"}",
                style = MaterialTheme.typography.bodyLarge,
                color = AppColors.TextSecondary
            )
        }
    }
}