package lesson18

abstract class Dice(private val sides: Int) {
    fun roll() {
        val result = (1..sides).random()
        println("Кость с $sides гранями: выпало $result.")
    }
}

class FourSidedDice : Dice(4)
class SixSidedDice : Dice(6)
class EightSidedDice : Dice(8)

fun main() {
    val dice: List<Dice> = listOf(FourSidedDice(), SixSidedDice(), EightSidedDice())

    for (die in dice) {
        die.roll()
    }
}
