package com.example.transcriptiveai.design.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.transcriptiveai.design.AppColors
import com.example.transcriptiveai.design.AppRadius
import com.example.transcriptiveai.design.AppSpacing
import com.example.transcriptiveai.feature.demo.ModelTier
import androidx.compose.ui.unit.dp

@Composable
fun TierSelector(
    selectedTier: ModelTier,
    onTierSelected: (ModelTier) -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.layout.Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm)
    ) {
        TierCard(
            title = "Instant",
            subtitle = "Fastest turnaround",
            selected = selectedTier == ModelTier.INSTANT,
            onClick = { onTierSelected(ModelTier.INSTANT) },
            modifier = Modifier.weight(1f)
        )

        TierCard(
            title = "Standard",
            subtitle = "Balanced",
            selected = selectedTier == ModelTier.STANDARD,
            onClick = { onTierSelected(ModelTier.STANDARD) },
            modifier = Modifier.weight(1f)
        )

        TierCard(
            title = "Thinking",
            subtitle = "Best accuracy",
            selected = selectedTier == ModelTier.THINKING,
            onClick = { onTierSelected(ModelTier.THINKING) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TierCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(AppRadius.lg),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) AppColors.AccentSoft else AppColors.Surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) AppColors.Accent else AppColors.Border
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = AppSpacing.xs)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.xs)
        ) {
            Text(
                text = title,
                color = if (selected) AppColors.Accent else AppColors.TextPrimary
            )
            Text(
                text = subtitle,
                color = AppColors.TextSecondary
            )
        }
    }
}