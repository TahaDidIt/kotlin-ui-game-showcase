package com.example.kotlin_ui_game_showcase_main.data

import kotlinx.serialization.Serializable
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.FontResource

/** Everything one GameSection needs. Each field after `id` matches a box in the layout diagram. */
data class Game(
    val id: String,
    val title: String,
    val body: GameBody,
    val caption: GameCaption,
    val assets: GameAssets,
)

data class GameAssets(
    val titleFont: FontResource? = null,
    val art1: DrawableResource,
    val art2: DrawableResource,
)

/** Box 2: A heading, and then an array of paragraphs. */
@Serializable
data class GameBody(
    val heading: String,
    val paragraphs: List<String>,
)

/** Box 3.2: a label and supporting text. */
@Serializable
data class GameCaption(
    val heading: String,
    val text: String,
)
