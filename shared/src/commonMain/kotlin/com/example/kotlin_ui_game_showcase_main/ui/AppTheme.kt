package com.example.kotlin_ui_game_showcase_main.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import kotlin_ui_game_showcase_main.shared.generated.resources.Fonetika_Bold
import kotlin_ui_game_showcase_main.shared.generated.resources.Fonetika_ExtraBold
import kotlin_ui_game_showcase_main.shared.generated.resources.Fonetika_Italic
import kotlin_ui_game_showcase_main.shared.generated.resources.Fonetika_Medium
import kotlin_ui_game_showcase_main.shared.generated.resources.Fonetika_Regular
import kotlin_ui_game_showcase_main.shared.generated.resources.Fonetika_SemiBold
import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import org.jetbrains.compose.resources.Font

private val AppColors =
    lightColorScheme(
        background = Color.White,
        // Colour for the dots in the background on home
        outlineVariant = Color(0xFFD6D6D6),
    )

@Composable
fun AppTheme(content: @Composable () -> Unit) {
  val bodyFont =
      FontFamily(
          Font(Res.font.Fonetika_Regular, FontWeight.Normal),
          Font(Res.font.Fonetika_Italic, FontWeight.Normal, FontStyle.Italic),
          Font(Res.font.Fonetika_Medium, FontWeight.Medium),
          Font(Res.font.Fonetika_SemiBold, FontWeight.SemiBold),
          Font(Res.font.Fonetika_Bold, FontWeight.Bold),
          Font(Res.font.Fonetika_ExtraBold, FontWeight.ExtraBold),
      )

  MaterialTheme(
      colorScheme = AppColors,
      typography = Typography(fontFamily = bodyFont),
      content = content,
  )
}
