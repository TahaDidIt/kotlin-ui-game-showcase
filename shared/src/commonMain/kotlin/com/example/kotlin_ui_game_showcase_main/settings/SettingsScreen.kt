package com.example.kotlin_ui_game_showcase_main.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.kotlin_ui_game_showcase_main.ui.AppTheme
import com.example.kotlin_ui_game_showcase_main.ui.previews.MiPad8Preview

private val SETTINGS_MARGIN = 32.dp

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
  Column(
      modifier =
          modifier
              .fillMaxSize()
              .background(color = Color.Gray)
              .safeDrawingPadding()
              .padding(SETTINGS_MARGIN),
  ) {
    Text(text = "Setting 1")
    Text(text = "Setting 2")
  }
}

@MiPad8Preview
@Composable
fun SettingsScreenPreview() {
  AppTheme {
    SettingsScreen()
  }
}
