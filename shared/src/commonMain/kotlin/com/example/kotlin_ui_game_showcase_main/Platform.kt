package com.example.kotlin_ui_game_showcase_main

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
