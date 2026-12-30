package com.example.kotlin_ui_game_showcase_main.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.kotlin_ui_game_showcase_main.data.Game
import com.example.kotlin_ui_game_showcase_main.data.mockGamesList
import com.example.kotlin_ui_game_showcase_main.ui.AppTheme
import com.example.kotlin_ui_game_showcase_main.ui.gameBody
import com.example.kotlin_ui_game_showcase_main.ui.gameHeading
import com.example.kotlin_ui_game_showcase_main.ui.previews.MiPad8Preview
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource

// Changeover point for title length
private val TITLE_WRAP_SIZE = 32.sp
// Max size for font when long enough for 2 lines (lower than if on one line)
private val TITLE_TWO_LINE_MAX_SIZE = 40.sp

/*
 * Container for a single game showcase. Stacks children top to bottom
 * Container layout based on the boxes layout (see README) and 3 fundamental building blocks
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
@Composable
fun GameSection(game: Game, modifier: Modifier = Modifier) {
  Column(modifier = modifier) {

    // Top half containing box 1 and 2
    Row(
        modifier = Modifier.weight(50f).fillMaxWidth(),
    ) {
      /*
       * BOX 1 - ART 1
       */
      Box(
          modifier =
              Modifier.weight(1f)
                  .fillMaxHeight()
                  .background(MaterialTheme.colorScheme.primaryFixedDim),
      ) {
        Image(
            painter = painterResource(game.assets.art1),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )

        /*
         * TITLE
         */
        val measurer = rememberTextMeasurer()
        BoxWithConstraints(
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 20.dp).fillMaxWidth(0.85f),
        ) {
          val titleStyle =
              TextStyle(
                  fontFamily = game.assets.titleFont?.let { FontFamily(Font(it)) },
                  lineHeight = 1.2.em,
              )
          /*
           Custom Title size solution - switch to 2 line titles at a given threshold
           Create title → measure width → check whether that goes over constraints
          */
          val needed =
              measurer
                  .measure(
                      text = game.title,
                      style = titleStyle.copy(fontSize = TITLE_WRAP_SIZE),
                      softWrap = false,
                  )
                  .size
                  .width
          val fitsOneLine = needed <= constraints.maxWidth

          Text(
              game.title,
              style = titleStyle,
              color = Color.White,
              maxLines = if (fitsOneLine) 1 else 2,
              overflow = TextOverflow.Ellipsis,
              textAlign = TextAlign.Center,
              autoSize =
                  TextAutoSize.StepBased(
                      minFontSize = 18.sp,
                      maxFontSize = if (fitsOneLine) 64.sp else TITLE_TWO_LINE_MAX_SIZE,
                  ),
              modifier = Modifier.fillMaxWidth(),
          )
        }
      }

      /*
       * BOX 2 - BODY
       */
      Box(
          modifier = Modifier.weight(1f).fillMaxHeight().background(Color.Black),
      ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          Text(
              game.body.heading,
              style = MaterialTheme.typography.gameHeading,
          )

          for (paragraph in game.body.paragraphs) {
            Text(
                paragraph,
                style = MaterialTheme.typography.gameBody,
            )
          }
        }
      }
    }

    /*
     * BOX 3 - ART 2
     */
    Box(
        modifier =
            Modifier.weight(31f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.tertiaryFixedDim),
    ) {
      Image(
          painter = painterResource(game.assets.art2),
          contentDescription = null,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
      )
    }

    /*
     * BOX 4 - CAPTION
     */
    Box(
        modifier = Modifier.weight(19f).fillMaxWidth().background(Color.Black),
    ) {
      Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Text(
            game.caption.heading,
            style = MaterialTheme.typography.gameHeading,
        )
        Text(
            game.caption.text,
            style = MaterialTheme.typography.gameBody,
        )
      }
    }
  }
}

// Preview game with home screen background and padding etc.
@MiPad8Preview
@Composable
fun GameOnHomePreview() {
  AppTheme {
    HomeScreen(games = mockGamesList, modifier = Modifier.fillMaxSize())
  }
}

// Preview for comparing font sizes during text formatting
@Preview(showBackground = true)
@Composable
fun SizePreview() {
  Column {
    listOf(12, 16, 24, 32).forEach { size ->
      Text("$size sp: The quick brown fox", fontSize = size.sp)
    }
  }
}
