package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlin_ui_game_showcase_main.shared.generated.resources.art_nier_1
import kotlin_ui_game_showcase_main.shared.generated.resources.art_nier_2
import kotlin_ui_game_showcase_main.shared.generated.resources.art_sekiro_1
import kotlin_ui_game_showcase_main.shared.generated.resources.art_sekiro_2
import kotlin_ui_game_showcase_main.shared.generated.resources.art_sekiro_3
import kotlin_ui_game_showcase_main.shared.generated.resources.athelas_bold
import kotlin_ui_game_showcase_main.shared.generated.resources.benguiat_book_regular

val mockGamesList =
    listOf(
        Game(
            id = "nier-automata",
            // * Experiment with different title lengths
            title = "NieR:\nAutomata",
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
                    "Lorem ipsum dolor sit amet",
                    listOf(
                        "Donec fermentum massa nibh, quis varius purus pellentesque eu. Interdum et malesuada fames ac ante ipsum primis in faucibus. Donec nec lorem consectetur, laoreet lectus non, sagittis nibh. Lorem ipsum dolor sit amet, consectetur adipiscing elit.",
                        "Proin orci tortor, semper non diam ac, facilisis pretium lectus. Aliquam tristique magna in felis lacinia tristique. Suspendisse potenti. Nunc ut ex non ex viverra suscipit. Ut mattis feugiat massa, at posuere nisl congue a. Fusce lobortis dapibus lectus ut tempor.",
                    ),
                ),
            caption =
                GameCaption(
                    "In imperdiet lacus commodo nulla feugiat tincidunt",
                    "Fusce luctus erat at neque sollicitudin, nec mattis orci ullamcorper. Nulla augue quam, egestas nec elit sit amet, tincidunt iaculis dui. Fusce eu finibus velit.",
                ),
        ),
        Game(
            id = "sekiro",
            title = "SEKIRO",
            assets =
                GameAssets(
                    titleFont = Res.font.athelas_bold,
                    art1 = Res.drawable.art_sekiro_1,
                    art2 = Res.drawable.art_sekiro_3,
                ),
            body =
                GameBody(
                    "Lorem ipsum dolor sit amet",
                    listOf(
                        "Donec fermentum massa nibh, quis varius purus pellentesque eu. Interdum et malesuada fames ac ante ipsum primis in faucibus. Donec nec lorem consectetur, laoreet lectus non, sagittis nibh. Lorem ipsum dolor sit amet, consectetur adipiscing elit.",
                        "Proin orci tortor, semper non diam ac, facilisis pretium lectus. Aliquam tristique magna in felis lacinia tristique. Suspendisse potenti. Nunc ut ex non ex viverra suscipit. Ut mattis feugiat massa, at posuere nisl congue a. Fusce lobortis dapibus lectus ut tempor.",
                    ),
                ),
            caption =
                GameCaption(
                    "In imperdiet lacus commodo nulla feugiat tincidunt",
                    "Fusce luctus erat at neque sollicitudin, nec mattis orci ullamcorper. Nulla augue quam, egestas nec elit sit amet, tincidunt iaculis dui. Fusce eu finibus velit.",
                ),
        ),
    )
