package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.compose_multiplatform

val mockGamesList =
    listOf(
        Game(
            id = "preview",
            title = "Preview Game",
            art1 = Res.drawable.compose_multiplatform,
            body = GameBody("Label", listOf(TextBlock("Heading", "Paragraph."))),
            art2 = Res.drawable.compose_multiplatform,
            caption = GameCaption("Caption label", "Supporting text."),
        ),
    )
