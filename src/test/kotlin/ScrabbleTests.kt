import io.ohme.calculateScore
import io.ohme.calculateScoreWithTriple
import io.ohme.chooseTiles
import io.ohme.fullBag
import io.ohme.letterDistribution
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.io.File

class ScrabbleTests {
    
    val dictionary: List<String> = File("dictionary.txt")
        .readLines()
        .map { it.uppercase() }

    @Test
    fun `1 - GUARDIAN gives score of 10`(){
        Assertions.assertEquals(10, calculateScore(word = "GUARDIAN"))
    }

    @Test
    fun `2 - Choose 7 random tiles`(){
        chooseTiles(amount = 7, toChooseFrom = letterDistribution.keys)
    }

    @Test
    fun `3 - Choose 7 random tiles from full bag`(){
        chooseTiles(amount = 7, toChooseFrom = fullBag)
    }

    @Test
    fun `4 - Find first word`(){
        val lettersRaw = chooseTiles(amount = 7, toChooseFrom = fullBag)

        val letters = lettersRaw.groupingBy { it }
            .eachCount()
        dictionary.firstOrNull { word ->
            val groupedLetters = word.groupingBy { it }
                .eachCount()
            groupedLetters.all { (char, count) ->
                val countInBag = letters[char] ?: 0
                countInBag >= count
            }
        }.also {
            println("First word that can be made from $lettersRaw is $it")
        }
    }

    @Test
    fun `5 - Find longest word`(){
        val lettersRaw = chooseTiles(amount = 7, toChooseFrom = fullBag)

        val letters = lettersRaw.groupingBy { it }
            .eachCount()
        val words = dictionary.filter { word ->
            val groupedLetters = word.groupingBy { it }
                .eachCount()
            groupedLetters.all { (char, count) ->
                val countInBag = letters[char] ?: 0
                countInBag >= count
            }
        }.also {
            println("All words that can be made from $lettersRaw is $it")
        }

        words.maxBy { it.length }.also {
            println("Longest word that can be made from $lettersRaw is $it")
        }
    }

    @Test
    fun `6 - Find highest scoring word`(){
        val lettersRaw = chooseTiles(amount = 7, toChooseFrom = fullBag)

        val letters = lettersRaw.groupingBy { it }
            .eachCount()
        val words = dictionary.filter { word ->
            val groupedLetters = word.groupingBy { it }
                .eachCount()
            groupedLetters.all { (char, count) ->
                val countInBag = letters[char] ?: 0
                countInBag >= count
            }
        }.also {
            println("All words that can be made from $lettersRaw is $it")
        }

        words.maxBy { calculateScore(word = it) }.also {
            println("Highest scoring word that can be made from $lettersRaw is $it with score: ${calculateScore(word = it)}")
        }
    }

    @Test
    fun `7 - Find highest scoring word if a single char can be triple`(){
        val lettersRaw = chooseTiles(amount = 7, toChooseFrom = fullBag)

        val letters = lettersRaw.groupingBy { it }
            .eachCount()
        val words = dictionary.filter { word ->
            val groupedLetters = word.groupingBy { it }
                .eachCount()
            groupedLetters.all { (char, count) ->
                val countInBag = letters[char] ?: 0
                countInBag >= count
            }
        }.also {
            println("All words that can be made from $lettersRaw is $it")
        }

        words.maxBy { calculateScoreWithTriple(word = it) }.also {
            println("Highest scoring word that can be made from $lettersRaw is $it with score: ${calculateScore(word = it)}")
        }
    }



}