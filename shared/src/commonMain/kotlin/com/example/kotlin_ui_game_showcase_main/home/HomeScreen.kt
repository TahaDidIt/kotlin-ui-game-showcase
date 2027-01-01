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

/*
 * Multiplier for how much the background dots scroll with the foreground distance scrolled
 * 1f means they move 1:1, 0.5f means they move half as much
 */
private const val PARALLAX_SCROLL_MULTIPLIER = 0.5f

@Composable
fun HomeScreen(games: List<Game>, modifier: Modifier = Modifier) {
  val pagerState = rememberPagerState(pageCount = { games.size })

  // Home-screen global wrapper
  Box(
      modifier =
          modifier.dottedBackground(MaterialTheme.colorScheme.outlineVariant) {
            // Calculate distance scrolled for background movement
            (pagerState.currentPage + pagerState.currentPageOffsetFraction) *
                pagerState.layoutInfo.pageSize *
                PARALLAX_SCROLL_MULTIPLIER
          },
  ) {
    VerticalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
      GameSection(
          game = games[page],
          modifier =
              Modifier.fillMaxSize()
                  .safeDrawingPadding()
                  .padding(GAME_MARGIN.dp)
                  .aspectRatio(GAME_ASPECT_RATIO)
                  .shadow(
                      GAME_SHADOW_ELEVATION.dp,
                      RoundedCornerShape(GAME_SHADOW_CORNER_RADIUS.dp),
                  ),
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
