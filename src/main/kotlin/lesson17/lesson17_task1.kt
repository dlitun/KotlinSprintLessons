package lesson17

class QuizElement(question: String, answer: String) {
    val question: String = question
        get() = field

    var answer: String = answer
        get() = field
        set(value) {
            field = value
        }
}

fun main() {
    val quiz = QuizElement("Сколько минут в одном часе?", "60")

    println("Вопрос: ${quiz.question}")
    println("Ответ: ${quiz.answer}")

    quiz.answer = "60 минут"
    println("Обновлённый ответ: ${quiz.answer}")
}
