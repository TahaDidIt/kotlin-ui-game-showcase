package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.allDrawableResources
import kotlinx.serialization.Serializable

@Serializable
data class GameJson(
    val id: String,
    val title: String,
    val art1: String,
    val body: GameBody,
    val art2: String,
    val caption: GameCaption,
)

fun GameJson.toGame(): Game =
    Game(
        id = id,
        title = title,
        art1 = Res.allDrawableResources.getValue(art1),
        body = body,
        art2 = Res.allDrawableResources.getValue(art2),
        caption = caption,
    )
