package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.art_nier_1
import kotlin_ui_game_showcase_main.shared.generated.resources.art_nier_2
import kotlin_ui_game_showcase_main.shared.generated.resources.benguiat_book_regular

val mockGamesList =
    listOf(
        Game(
            id = "nier-automata",
            // * Experiment with different title lengths
            title = "NieR:Automata",
            //            title = "SEKIRO",
            //            title = "The Legend of Zelda: Breath of the Wild",
            //            title = "The Legend of Zelda",
            assets =
                GameAssets(
                    titleFont = Res.font.benguiat_book_regular,
                    art1 = Res.drawable.art_nier_1,
                    art2 = Res.drawable.art_nier_2,
                ),
            body =
                GameBody(
                    "Label",
                    listOf(
                        TextBlock("First heading", "First paragraph."),
                        TextBlock("Second heading", "Second paragraph."),
                    ),
                ),
            caption = GameCaption("Caption label", "Supporting text."),
        ),
    )
