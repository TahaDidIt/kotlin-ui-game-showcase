package com.example.kotlin_ui_game_showcase_main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.games

@Composable
fun GameSection(game: Game, modifier: Modifier = Modifier) {
  // Container for a single game showcase. Stacks children top to bottom
  Column(modifier = modifier) {

    // Top half containing box 1 and 2
    Row(
        modifier = Modifier.weight(50f).fillMaxWidth(),
    ) {
      // BOX 1 - ART 1
      Box(
          modifier =
              Modifier.weight(1f)
                  .fillMaxHeight()
                  .background(MaterialTheme.colorScheme.primaryFixedDim),
      )

      // BOX 2 - BODY
      Box(
          modifier =
              Modifier.weight(1f).fillMaxHeight().background(MaterialTheme.colorScheme.primary),
      )
    }

    // BOX 3 - ART 2
    Box(
        modifier =
            Modifier.weight(31f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.tertiaryFixedDim),
    )

    // BOX 4 - Caption
    Box(
        modifier =
            Modifier.weight(19f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.tertiary),
    )
  }
}

@Preview(widthDp = 800, heightDp = 1200)
@Composable
fun GameSectionPreview() {
  MaterialTheme {
    GameSection(game = games.first(), modifier = Modifier.fillMaxSize())
  }
}

/*
 * Container layout based on the boxes layout and 3 fundamental building blocks
 *
 * Column                     the whole section
 * ├─ Row                     top part
 * │  ├─ Box                  art 1
 * │  │  └─ Text              title, layered on the art
 * │  └─ Box                  body text
 * ├─ Box                     art 2
 * └─ Box                     caption
 *
 *
 */
