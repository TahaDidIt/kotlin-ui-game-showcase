package com.example.kotlin_ui_game_showcase_main.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.mockGamesList

@Composable
fun HomeScreen(games: List<Game>, modifier: Modifier = Modifier) {
  GameSection(game = games.first(), modifier = modifier)
}

@Preview(widthDp = 800, heightDp = 1200)
@Composable
fun HomeScreenPreview() {
  MaterialTheme {
    HomeScreen(games = mockGamesList, modifier = Modifier.fillMaxSize())
  }
}
