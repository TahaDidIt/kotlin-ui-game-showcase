package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.DrawableResource

/** Everything one GameSection needs. Each field after `id` matches a box in the layout diagram. */
data class Game(
    val id: String,
    val title: String,
    val art1: DrawableResource,
    val body: GameBody,
    val art2: DrawableResource,
    val caption: GameCaption,
)

/** Box 2: a small label, then heading and paragraph pairs. */
data class GameBody(
    val label: String,
    val blocks: List<TextBlock>,
)

data class TextBlock(
    val heading: String,
    val paragraph: String,
)

/** Box 3.2: a small label, a quote and supporting text. */
data class GameCaption(
    val label: String,
    val quote: String,
    val text: String,
)

// TODO: replace the placeholder text, and the template image used for art1 and art2.
val games: List<Game> =
    listOf(
        Game(
            id = "nier-automata",
            title = "NieR:Automata",
            art1 = Res.drawable.compose_multiplatform,
            body =
                GameBody(
                    label = "Label",
                    blocks =
                        listOf(
                            TextBlock(heading = "First heading", paragraph = "First paragraph."),
                            TextBlock(heading = "Second heading", paragraph = "Second paragraph."),
                        ),
                ),
            art2 = Res.drawable.compose_multiplatform,
            caption =
                GameCaption(
                    label = "Caption label",
                    quote = "Quote goes here.",
                    text = "Supporting text.",
                ),
        ),
        Game(
            id = "game-two",
            title = "Game Two",
            art1 = Res.drawable.compose_multiplatform,
            body =
                GameBody(
                    label = "Label",
                    blocks =
                        listOf(
                            TextBlock(heading = "First heading", paragraph = "First paragraph."),
                        ),
                ),
            art2 = Res.drawable.compose_multiplatform,
            caption =
                GameCaption(
                    label = "Caption label",
                    quote = "Quote goes here.",
                    text = "Supporting text.",
                ),
        ),
    )
