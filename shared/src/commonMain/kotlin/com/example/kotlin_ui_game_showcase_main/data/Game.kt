package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.compose_multiplatform
import kotlinx.serialization.Serializable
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
@Serializable
data class GameBody(
    val label: String,
    val blocks: List<TextBlock>,
)

@Serializable
data class TextBlock(
    val heading: String,
    val paragraph: String,
)

/** Box 3.2: a label and supporting text. */
@Serializable
data class GameCaption(
    val label: String,
    val text: String,
)

