package com.example.kotlin_ui_game_showcase_main.data

import kotlin_ui_game_showcase_main.shared.generated.resources.Res
import kotlinx.serialization.json.Json

/*
 * Parse and load games from the JSON games list file
 * First serialises them into the GameJson object and then maps to the core Game object
 */
suspend fun loadGames(): List<Game> {
  val bytes = Res.readBytes("files/gameslist.json")
  val text = bytes.decodeToString()
  val parsed = Json.decodeFromString<List<GameJson>>(text)
  return parsed.map { it.toGame() }
}
