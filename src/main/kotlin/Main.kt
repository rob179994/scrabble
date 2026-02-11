package io.ohme

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Scrabble"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }
}

val letterPoints: Map<Char, Int> = mapOf(
    'E' to 1,
    'A' to 1,
    'I' to 1,
    'O' to 1,
    'N' to 1,
    'R' to 1,
    'T' to 1,
    'L' to 1,
    'S' to 1,
    'U' to 1,

    'D' to 2,
    'G' to 2,

    'B' to 3,
    'C' to 3,
    'M' to 3,
    'P' to 3,

    'F' to 4,
    'H' to 4,
    'V' to 4,
    'W' to 4,
    'Y' to 4,

    'K' to 5,

    'J' to 8,
    'X' to 8,

    'Q' to 10,
    'Z' to 10
)

val letterDistribution = mapOf(
    'E' to 12,

    'A' to 9,
    'I' to 9,

    'O' to 8,

    'N' to 6,
    'R' to 6,
    'T' to 6,

    'L' to 4,
    'S' to 4,
    'U' to 4,
    'D' to 4,

    'G' to 3,

    'B' to 2,
    'C' to 2,
    'M' to 2,
    'P' to 2,
    'F' to 2,
    'H' to 2,
    'V' to 2,
    'W' to 2,
    'Y' to 2,

    'K' to 1,
    'J' to 1,
    'X' to 1,
    'Q' to 1,
    'Z' to 1
)

val fullBag: List<Char> = letterDistribution.entries
    .flatMap { (character, distribution) ->
        (0 until distribution).map { character }
    }.also {
        println("Full bag: $it")
    }

fun calculateScore(word: String): Int = word.sumOf { character ->
    letterPoints[character] ?: 0
}.also {
    println("Score for word: $word is $it")
}

fun calculateScoreWithTriple(word: String): Int {
    val wordScore = calculateScore(word = word)

    val maxLetterScore = letterPoints[word.maxBy { letterPoints[it] ?: 0 }] ?: 0
    
    return wordScore + (maxLetterScore * 2)
}

fun chooseTiles(amount: Int, toChooseFrom: Collection<Char>): List<Char>
    = toChooseFrom.shuffled().take(amount).also {
    println("Chosen letters ${it.joinToString("|")}")
}