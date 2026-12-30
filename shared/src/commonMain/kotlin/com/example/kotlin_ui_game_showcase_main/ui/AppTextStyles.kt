package com.example.kotlin_ui_game_showcase_main.ui

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Game showcase

val Typography.gameHeading: TextStyle
  get() =
      TextStyle(
          fontFamily = bodyMedium.fontFamily,
          fontWeight = FontWeight.Bold,
          fontSize = 24.sp,
      )

val Typography.gameLabel: TextStyle
  get() =
      TextStyle(
          fontFamily = bodyMedium.fontFamily,
          fontWeight = FontWeight.Medium,
          fontSize = 12.sp,
      )

val Typography.gameBody: TextStyle
  get() =
      TextStyle(
          fontFamily = bodyMedium.fontFamily,
          fontWeight = FontWeight.Normal,
          fontSize = 16.sp,
      )

// App UI
