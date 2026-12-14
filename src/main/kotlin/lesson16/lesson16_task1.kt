package lesson16

class Dice {
    private val number = (1..6).random()

    fun printNumber() {
        println("Выпало число: $number")
    }
}

fun main() {
    val dice = Dice()
    dice.printNumber()
}
