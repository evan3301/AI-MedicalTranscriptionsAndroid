package com.example.transcriptiveai.design

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.transcriptiveai.ui.theme.TranscriptiveAITheme

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    TranscriptiveAITheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = AppColors.Background
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppColors.Background)
            ) {
                content()
            }
        }
    }
}