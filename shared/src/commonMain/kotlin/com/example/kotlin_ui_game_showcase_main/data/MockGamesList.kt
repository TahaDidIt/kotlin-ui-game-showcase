package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.art_nier_1
import kotlin_ui_game_showcase_main.shared.generated.resources.art_nier_2

val mockGamesList =
    listOf(
        Game(
            id = "nier-automata",
            title = "NieR: Automata",
            art1 = Res.drawable.art_nier_1,
            body =
                GameBody(
                    "Label",
                    listOf(
                        TextBlock("First heading", "First paragraph."),
                        TextBlock("Second heading", "Second paragraph."),
                    ),
                ),
            art2 = Res.drawable.art_nier_2,
            caption = GameCaption("Caption label", "Supporting text."),
        ),
    )
