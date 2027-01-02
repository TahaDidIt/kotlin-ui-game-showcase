package com.example.kotlin_ui_game_showcase_main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.loadGames
import com.example.kotlin_ui_game_showcase_main.home.HomeScreen
import com.example.kotlin_ui_game_showcase_main.settings.SettingsScreen
import com.example.kotlin_ui_game_showcase_main.ui.AppTheme
import com.example.kotlin_ui_game_showcase_main.ui.previews.MiPad8Preview

@Composable
@MiPad8Preview
fun App() {
  AppTheme {
    var games by remember { mutableStateOf<List<Game>>(emptyList()) }
    val screenPagerState = rememberPagerState(pageCount = { 2 })

    LaunchedEffect(Unit) {
      games = loadGames()
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
      HorizontalPager(state = screenPagerState) { page ->
        when (page) {
          0 ->
              if (games.isNotEmpty()) {
                HomeScreen(games = games, modifier = Modifier.fillMaxSize())
              }
          1 -> SettingsScreen()
        }
      }
    }
  }
}

//    MaterialTheme {
//        var showContent by remember { mutableStateOf(false) }
//        Column(
//            modifier = Modifier
//                .background(MaterialTheme.colorScheme.primaryContainer)
//                .safeContentPadding()
//                .fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//        ) {
//            Button(onClick = { showContent = !showContent }) {
//                Text("Click me!")
//            }
//            AnimatedVisibility(showContent) {
//                val greeting = remember { Greeting().greet() }
//                Column(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                ) {
//                    Image(painterResource(Res.drawable.compose_multiplatform), null)
//                    Text("Compose: $greeting")
//                }
//            }
//        }
//    }
