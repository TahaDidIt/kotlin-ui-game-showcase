package com.example.kotlin_ui_game_showcase_main

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}
