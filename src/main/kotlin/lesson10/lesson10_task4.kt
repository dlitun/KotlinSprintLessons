package lesson10

package lesson10

private const val PLAYER_WIN = 1
private const val COMPUTER_WIN = -1
private const val DRAW = 0

fun main() {
    var wins = 0

    while (true) {
        val result = playRound()
        if (result == PLAYER_WIN) {
            wins++
        }

        println("Хотите бросить кости еще раз? Введите Да или Нет")
        val answer = readLine()?.trim()

        if (answer?.equals("да", ignoreCase = true) != true) {
            println("Игра окончена. Вы выиграли $wins раз(а).")
            break
        }
    }
}

fun rollDice(): Int {
    return (1..6).random()
}

fun playRound(): Int {
    val player = rollDice()
    val computer = rollDice()

    println("Игрок бросил: $player")
    println("Компьютер бросил: $computer")

    if (player > computer) {
        println("Победило человечество!")
        return PLAYER_WIN
    } else if (computer > player) {
        println("Победила машина!")
        return COMPUTER_WIN
    } else {
        println("Победила дружба!")
        return DRAW
    }
}