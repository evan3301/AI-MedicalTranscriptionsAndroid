package com.example.transcriptiveai.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
fun PrimaryActionCard(
    isRunning: Boolean,
    onClick: () -> Unit,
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
                text = "Run the full pipeline",
                style = MaterialTheme.typography.titleLarge,
                color = AppColors.TextPrimary
            )

            Text(
                text = "Uploads bundled training data, trains the selected model, then runs a sample diagnosis.",
                style = MaterialTheme.typography.bodyLarge,
                color = AppColors.TextSecondary
            )

            Button(
                onClick = onClick,
                enabled = !isRunning,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(AppRadius.lg),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Accent,
                    contentColor = Color.White,
                    disabledContainerColor = AppColors.SurfaceSecondary,
                    disabledContentColor = AppColors.TextSecondary
                )
            ) {
                Text(
                    text = if (isRunning) "Running..." else "Run Demo",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}