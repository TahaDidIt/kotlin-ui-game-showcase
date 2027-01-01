package com.example.kotlin_ui_game_showcase_main.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.kotlin_ui_game_showcase_main.ui.previews.MiPad8Preview

private val DOT_SPACING = 20
private val DOT_RADIUS = 1.5

/*
 * Dotted background effect that moves the grid along with scrolling
 */
fun Modifier.dottedBackground(color: Color, scroll: () -> Float = { 0f }): Modifier = drawBehind {
  val spacing = DOT_SPACING.dp.toPx()
  var x = spacing / 2
  while (x < size.width) {
    var y = (spacing / 2 - scroll()).mod(spacing)
    while (y < size.height) {
      drawCircle(
          color,
          DOT_RADIUS.dp.toPx(),
          Offset(x, y),
      )
      y += spacing
    }
    x += spacing
  }
}

@MiPad8Preview
@Composable
private fun DottedBackgroundPreview() {
  AppTheme {
    Box(
        Modifier.fillMaxSize().dottedBackground(MaterialTheme.colorScheme.outlineVariant),
    )
  }
}
