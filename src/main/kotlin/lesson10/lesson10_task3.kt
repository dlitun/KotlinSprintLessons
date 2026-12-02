package lesson10

fun main() {
    println("Введите длину пароля:")
    val length = readLine()?.toIntOrNull()

    if (length == null || length <= 0) {
        println("Введите целое число больше нуля.")
        return
    }

    val password = generatePassword(length)
    println("Сгенерированный пароль: $password")
}

fun generatePassword(length: Int): String {
    val digits = "0123456789"
    val symbols = """!"#$%&'()*+,-./ """
    var password = ""

    for (i in 0 until length) {
        password += if (i % 2 == 0) {
            digits.random()
        } else {
            symbols.random()
        }
    }

    return password
}
