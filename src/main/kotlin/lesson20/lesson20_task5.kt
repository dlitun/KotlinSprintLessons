package lesson20

class Robot {
    private val phrases = listOf(
        "Привет, землянин!",
        "Системы в норме.",
        "Готов к новой задаче.",
        "Батарея заряжена.",
        "Миссия выполнена.",
    )
    private var modifier: (String) -> String = { phrase -> phrase }

    fun say() {
        val phrase = phrases.random()
        println(modifier(phrase))
    }

    fun setModifier(newModifier: (String) -> String) {
        modifier = newModifier
    }
}

fun main() {
    val robot = Robot()

    robot.say()
    robot.setModifier { phrase -> phrase.reversed() }
    robot.say()
}
