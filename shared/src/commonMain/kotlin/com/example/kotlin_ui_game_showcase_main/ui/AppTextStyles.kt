package com.example.kotlin_ui_game_showcase_main.ui

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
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
          color = Color.White,
      )

// TODO: If label is ever needed, a clean sans-serif all-caps label would be nice
val Typography.gameLabel: TextStyle
  get() =
      TextStyle(
          fontFamily = bodyMedium.fontFamily,
          fontWeight = FontWeight.Medium,
          fontSize = 12.sp,
          color = Color.White,
      )

val Typography.gameBody: TextStyle
  get() =
      TextStyle(
          fontFamily = bodyMedium.fontFamily,
          fontWeight = FontWeight.Normal,
          fontSize = 16.sp,
          color = Color.White,
      )

// App UI
