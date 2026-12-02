package lesson10

private const val VALID_LOGIN = "user@example.com"
private const val VALID_PASSWORD = "qwerty123"
private const val TOKEN_LENGTH = 32
private const val LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
private const val DIGITS = "0123456789"
private const val TOKEN_CHARACTERS = LETTERS + DIGITS

private val savedCart = listOf(
    "Ноутбук 14\"",
    "Беспроводная мышь",
    "Рюкзак для ноутбука",
    "Переходник USB-C → HDMI"
)

fun main() {
    val login = "user@example.com"
    val password = "qwerty123"

    val token = authorize(login, password)
    if (token == null) {
        println("Логин или пароль неверны. Авторизация не удалась.")
        return
    }

    println("Авторизация успешна!")
    println("Содержимое корзины:")

    for (item in getCart(token)) {
        println("- $item")
    }
}

private fun authorize(login: String, password: String): String? =
    if (login == VALID_LOGIN && password == VALID_PASSWORD) {
        generateToken()
    } else {
        null
    }

private fun generateToken(): String {
    val characters = mutableListOf(LETTERS.random(), DIGITS.random())

    repeat(TOKEN_LENGTH - 2) {
        characters.add(TOKEN_CHARACTERS.random())
    }

    characters.shuffle()
    return characters.joinToString("")
}

private fun getCart(token: String): List<String> {
    require(token.length == TOKEN_LENGTH)
    return savedCart
}