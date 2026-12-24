package com.example.kotlin_ui_game_showcase_main.tutorial

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
 * KOTLIN + COMPOSE BASICS
 *
 * Read from top to bottom. Nothing in your app uses this file.
 * You can edit it, break it, or delete it safely.
 *
 * PART A: KOTLIN               PART B: COMPOSE
 *   1. Variables                 8. What a composable is
 *   2. Functions                 9. Layout: Column, Row, Box
 *   3. If and when              10. Modifier
 *   4. Null safety              11. State
 *   5. Classes                  12. Passing state and events
 *   6. Lists and loops          13. Showing a list
 *   7. Lambdas                  14. Everything on one screen
 *
 * SYMBOL CHEAT SHEET
 *   val x = 1        cannot be reassigned   (JS: const)
 *   var x = 1        can be reassigned      (JS: let)
 *   x: Int           the type comes AFTER the name
 *   "Hi $name"       puts a value in text   (JS: `Hi ${name}`)
 *   String?          may be null
 *   a?.b             read b only if a is not null
 *   a ?: b           use b if a is null     (JS: a ?? b)
 *   { x -> ... }     lambda                 (JS: (x) => ...)
 *   it               the default name for a lambda's only parameter
 *   @Something       annotation, same as Java
 */


// ============================================================
// PART A: KOTLIN
// ============================================================

// ---------- 1. Variables ----------

fun variablesExample() {
    val title = "Chess"         // Kotlin works out that this is a String.
    val players: Int = 2        // You can also write the type yourself.
    var score = 0               // var, because it changes below.

    score = score + 10
    // title = "Go"             // Error: a val cannot be reassigned.

    println("$title has $players players. Score: $score")
    println("Next score: ${score + 10}")   // Use ${ } for an expression.
}
// No semicolons are needed. Prefer val, and use var only when you must.


// ---------- 2. Functions ----------

// fun name(parameter: Type): ReturnType
fun add(a: Int, b: Int): Int {
    return a + b
}

// Short form, for a single expression. It does the same job as add().
fun addShort(a: Int, b: Int): Int = a + b

// A parameter can have a default value.
// No return type means it returns nothing, like void in Java.
fun greet(name: String, greeting: String = "Hello") {
    println("$greeting, $name!")
}

fun callingFunctions() {
    greet("Taha")                           // Hello, Taha!
    greet("Taha", "Welcome")                // Welcome, Taha!
    greet(name = "Taha", greeting = "Hey")  // Named arguments. Compose uses these a lot.
}
// Unlike Java, a function does not have to live inside a class.


// ---------- 3. If and when ----------

// if can give back a value. Kotlin has no a ? b : c.
fun resultText(won: Boolean): String = if (won) "You won" else "You lost"

// when is like a cleaner switch. It needs no break.
fun rank(score: Int): String = when {
    score >= 100 -> "Gold"
    score >= 50 -> "Silver"
    else -> "Bronze"
}


// ---------- 4. Null safety ----------

// String can never be null. String? can be null.
fun subtitleLength(subtitle: String?): Int {
    // subtitle.length          // Error: subtitle might be null.
    return subtitle?.length ?: 0
    // ?.  gives null if subtitle is null.
    // ?:  then swaps that null for 0.
}


// ---------- 5. Classes ----------

// A data class holds data. It is like a Java record.
// Kotlin writes equals, hashCode, toString and copy for you.
data class Game(
    val name: String,
    val players: Int,
    val subtitle: String? = null,
)

fun classExample() {
    val chess = Game(name = "Chess", players = 2)   // There is no "new" keyword.
    val teamChess = chess.copy(players = 4)         // Like { ...chess, players: 4 } in JS.
    println(teamChess.name)                         // No getName() needed.
}


// ---------- 6. Lists and loops ----------

val sampleGames = listOf(
    Game("Chess", 2),
    Game("Solitaire", 1),
    Game("Ludo", 4, subtitle = "A family classic"),
)

fun listExample() {
    for (game in sampleGames) {
        println(game.name)
    }

    val names = sampleGames.map { it.name }                 // Same idea as JS map.
    val multiplayer = sampleGames.filter { it.players > 1 } // Same idea as JS filter.
    println("$names, ${multiplayer.size} multiplayer")
}


// ---------- 7. Lambdas ----------

// A lambda is a function you can store or pass around.
// The type (Int) -> Int means "takes an Int, returns an Int".
val double: (Int) -> Int = { number -> number * 2 }

// () -> Unit means "takes nothing, returns nothing". Unit is Kotlin's void.
fun runTwice(action: () -> Unit) {
    action()
    action()
}

fun lambdaExample() {
    println(double(4))                  // 8

    runTwice({ println("Hi") })         // The normal way.
    runTwice { println("Hi") }          // Same thing. This is a "trailing lambda".
}
// If the LAST argument is a lambda, it can move outside the ( ).
// If it is the only argument, the ( ) can go too.
// This is why Compose code looks like Column { ... }.


// ============================================================
// PART B: COMPOSE
// ============================================================

// ---------- 8. What a composable is ----------

// A composable is a function that describes a piece of UI.
// It is like a React function component, with three differences:
//   - It is marked with @Composable.
//   - It does not return JSX. Calling Text() adds text to the screen.
//   - Its parameters are its props.
//
// Rules:
//   - Only a composable can call another composable.
//   - Names start with a capital letter.
@Composable
fun GameTitle(name: String) {
    Text(
        text = name,
        style = MaterialTheme.typography.titleLarge,
    )
}

// @Preview shows a composable in the IDE without running the app.
// A preview function takes no parameters.
@Preview
@Composable
fun GameTitlePreview() {
    TutorialFrame { GameTitle(name = "Chess") }
}


// ---------- 9. Layout: Column, Row, Box ----------

// Column = top to bottom       (CSS: flex-direction: column)
// Row    = side by side        (CSS: flex-direction: row)
// Box    = stacked in layers   (CSS: position: absolute children)
@Composable
fun LayoutExample() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Top")
        Text("Below it")

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Left")
            Text("Right")
        }

        Box(contentAlignment = Alignment.Center) {
            Button(onClick = { }) { Text("Behind the label") }
            Text("In front")
        }
    }
}
// dp is a size unit. It looks about the same size on every screen density.

@Preview
@Composable
fun LayoutExamplePreview() {
    TutorialFrame { LayoutExample() }
}


// ---------- 10. Modifier ----------

// A Modifier changes how a composable looks or behaves.
// Think of it as style and className in one chain.
// ORDER MATTERS. Each step wraps the steps after it.
@Composable
fun ModifierExample() {
    val colour = MaterialTheme.colorScheme.primaryContainer

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Colour first, then padding: the padding is coloured in.
        Text("Big coloured area", Modifier.background(colour).padding(16.dp))

        // Padding first, then colour: the padding stays empty.
        Text("Small coloured area", Modifier.padding(16.dp).background(colour))
    }
}

@Preview
@Composable
fun ModifierExamplePreview() {
    TutorialFrame { ModifierExample() }
}


// ---------- 11. State ----------

// State is a value the UI watches.
// When it changes, Compose runs the composables that read it again.
// This is called recomposition. React calls it a re-render.
@Composable
fun Counter() {
    // React: const [count, setCount] = useState(0)
    var count by remember { mutableStateOf(0) }
    // mutableStateOf(0)  makes a value that Compose watches.
    // remember           keeps it when the function runs again.
    // by                 lets you write count instead of count.value.

    Button(onClick = { count++ }) {     // No setCount. Just change it.
        Text("Clicked $count times")
    }
}
// remember is lost when the screen rotates.
// rememberSaveable keeps the value. Look at that one later.

@Preview
@Composable
fun CounterPreview() {
    TutorialFrame { Counter() }
}


// ---------- 12. Passing state and events ----------

// This child owns no state. It gets a value and reports clicks.
// It is the same as passing a value and an onClick prop in React.
@Composable
fun LikeButton(
    liked: Boolean,                     // State comes down.
    onToggle: () -> Unit,               // Events go up.
    modifier: Modifier = Modifier,      // Lets the caller adjust the layout.
) {
    Button(onClick = onToggle, modifier = modifier) {
        Text(if (liked) "Liked" else "Like")
    }
}

// The parent owns the state.
// React calls this "lifting state up". Compose calls it "state hoisting".
@Composable
fun LikeSection() {
    var liked by remember { mutableStateOf(false) }

    LikeButton(
        liked = liked,
        onToggle = { liked = !liked },
    )
}

@Preview
@Composable
fun LikeSectionPreview() {
    TutorialFrame { LikeSection() }
}


// ---------- 13. Showing a list ----------

// Use normal Kotlin inside a composable: if, for, forEach.
@Composable
fun GameList(games: List<Game>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        games.forEach { game ->
            Column {
                GameTitle(name = game.name)
                Text("${game.players} player(s)")

                // React: {game.subtitle && <Text />}
                if (game.subtitle != null) {
                    Text(game.subtitle)
                }
            }
        }
    }
}

@Preview
@Composable
fun GameListPreview() {
    TutorialFrame { GameList(games = sampleGames) }
}


// ---------- 14. Everything on one screen ----------

// To see this on your phone:
//   1. Open App.kt.
//   2. Replace everything inside App() { ... } with TutorialScreen().
//   3. Let the IDE import it, then run the app.
@Composable
fun TutorialScreen() {
    TutorialFrame {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())  // Makes the column scroll.
                .safeDrawingPadding()                   // Avoids the status bar and camera.
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            GameTitle(name = "Tutorial")
            LayoutExample()
            ModifierExample()
            Counter()
            LikeSection()
            GameList(games = sampleGames)
        }
    }
}

@Preview
@Composable
fun TutorialScreenPreview() {
    TutorialScreen()
}

// A composable can take other composables as a parameter.
// This is like the children prop in React.
@Composable
fun TutorialFrame(content: @Composable () -> Unit) {
    MaterialTheme {     // Supplies the colours and text styles.
        Surface {       // Supplies a background colour.
            content()
        }
    }
}


// ============================================================
// TRY IT (small edits, one at a time)
//   1. Add a fourth game to sampleGames.
//   2. Make Counter go up by 5.
//   3. Add a "Reset" button to Counter.
//   4. Write your own composable with a @Preview.
// ============================================================
