package com.example.kotlin_ui_game_showcase_main.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColors =
    lightColorScheme(
        background = Color.White,
        // Colour for the dots in the background on home
        outlineVariant = Color(0xFFD6D6D6),
    )

@Composable
fun AppTheme(content: @Composable () -> Unit) {
  MaterialTheme(colorScheme = AppColors, content = content)
}
