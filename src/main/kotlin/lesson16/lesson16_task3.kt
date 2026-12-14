package lesson16

class User(val login: String, private val password: String) {
    fun validatePassword(input: String): Boolean = input == password
}

fun main() {
    val user = User("ivan", "учебный-пароль")
    val valid = user.validatePassword("учебный-пароль")
    val invalid = user.validatePassword("другой-пароль")

    println("Логин: ${user.login}")
    println("Совпадение для верного пароля: $valid")
    println("Совпадение для неверного пароля: $invalid")
}
