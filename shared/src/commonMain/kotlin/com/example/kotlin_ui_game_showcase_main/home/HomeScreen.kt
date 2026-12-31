package com.example.kotlin_ui_game_showcase_main.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.mockGamesList
import com.example.kotlin_ui_game_showcase_main.ui.AppTheme
import com.example.kotlin_ui_game_showcase_main.ui.dottedBackground
import com.example.kotlin_ui_game_showcase_main.ui.previews.MiPad8Preview

private const val GAME_MARGIN = 50
private const val GAME_ASPECT_RATIO = 4f / 5f
private const val GAME_SHADOW_ELEVATION = 12
private const val GAME_SHADOW_CORNER_RADIUS = 32

@Composable
fun HomeScreen(games: List<Game>, modifier: Modifier = Modifier) {
  val pagerState = rememberPagerState(pageCount = { games.size })

  // Home-screen global wrapper
  Box(
      modifier =
          modifier.dottedBackground(MaterialTheme.colorScheme.outlineVariant).safeDrawingPadding(),
  ) {
    VerticalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
        GameSection(
            game = games[page],
            modifier =
                Modifier.fillMaxSize()
                    .padding(GAME_MARGIN.dp)
                    .aspectRatio(GAME_ASPECT_RATIO)
                    .shadow(GAME_SHADOW_ELEVATION.dp, RoundedCornerShape(GAME_SHADOW_CORNER_RADIUS.dp)),
        )
    }
  }
}

@MiPad8Preview
@Composable
fun HomeScreenPreview() {
  AppTheme {
    HomeScreen(games = mockGamesList, modifier = Modifier.fillMaxSize())
  }
}
