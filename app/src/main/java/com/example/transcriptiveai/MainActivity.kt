package com.example.transcriptiveai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.transcriptiveai.design.AppTheme
import com.example.transcriptiveai.feature.demo.DemoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppTheme {
                DemoScreen(app = application)
            }
        }
    }
}