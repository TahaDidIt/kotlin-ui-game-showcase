package com.example.kotlin_ui_game_showcase_main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.loadGames
import com.example.kotlin_ui_game_showcase_main.home.HomeScreen

@Composable
@Preview
fun App() {
  MaterialTheme {
    var games by remember { mutableStateOf<List<Game>>(emptyList()) }

    LaunchedEffect(Unit) {
      games = loadGames()
    }

    if (games.isNotEmpty()) {
      HomeScreen(games = games, modifier = Modifier.fillMaxSize().safeDrawingPadding())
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
