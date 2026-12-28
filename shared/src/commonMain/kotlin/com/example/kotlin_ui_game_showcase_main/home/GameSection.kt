package com.example.kotlin_ui_game_showcase_main.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.mockGamesList
import com.example.kotlin_ui_game_showcase_main.ui.previews.MiPad8Preview
import org.jetbrains.compose.resources.painterResource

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
      ) {
        Image(
            painter = painterResource(game.art1),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Text(game.title, style = MaterialTheme.typography.titleLarge, color = Color.White)
      }

      // BOX 2 - BODY
      Box(
          modifier = Modifier.weight(1f).fillMaxHeight().background(Color.Black),
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text(game.body.label, style = MaterialTheme.typography.bodyLarge, color = Color.White)

          game.body.blocks.forEach { (val heading, val paragraph) ->
            Text(
                heading,
                style = MaterialTheme.typography.bodyMediumEmphasized,
                color = Color.White,
            )
            Text(paragraph, style = MaterialTheme.typography.bodyMedium, color = Color.White)
          }
        }
      }
    }

    // BOX 3 - ART 2
    Box(
        modifier =
            Modifier.weight(31f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.tertiaryFixedDim),
    ) {
      Image(
          painter = painterResource(game.art2),
          contentDescription = null,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
      )
    }

    // BOX 4 - Caption
    Box(
        modifier = Modifier.weight(19f).fillMaxWidth().background(Color.Black),
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Text(game.caption.label, style = MaterialTheme.typography.labelMedium, color = Color.White)
        Text(game.caption.text, style = MaterialTheme.typography.bodyMedium, color = Color.White)
      }
    }
  }
}

@MiPad8Preview
@Composable
fun GameSectionPreview() {
  MaterialTheme {
    GameSection(game = mockGamesList.first(), modifier = Modifier.fillMaxSize())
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
