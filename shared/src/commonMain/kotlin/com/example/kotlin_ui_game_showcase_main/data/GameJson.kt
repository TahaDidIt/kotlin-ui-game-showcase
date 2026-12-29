package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.allDrawableResources
import kotlin_ui_game_showcase_main.shared.generated.resources.allFontResources
import kotlinx.serialization.Serializable

@Serializable
data class GameJson(
    val id: String,
    val title: String,
    val body: GameBody,
    val caption: GameCaption,
    val assets: GameAssetsJson,
)

@Serializable
data class GameAssetsJson(
    val titleFont: String? = null,
    val art1: String,
    val art2: String,
)

fun GameJson.toGame(): Game =
    Game(
        id = id,
        title = title,
        body = body,
        caption = caption,
        assets =
            GameAssets(
                // Handles titleFont nullability
                assets.titleFont?.let { Res.allFontResources.getValue(it) },
                Res.allDrawableResources.getValue(assets.art1),
                Res.allDrawableResources.getValue(assets.art2),
            ),
    )
