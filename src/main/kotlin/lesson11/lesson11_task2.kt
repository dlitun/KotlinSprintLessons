package lesson11

class User2(
    val id: Int,
    val login: String,
    var password: String,
    val email: String,
    var bio: String = "",
) {
    fun printInfo() {
        println("ID: $id, Логин: $login, Пароль: $password, Почта: $email, Биография: $bio")
    }

    fun editBio() {
        println("Введите биографию:")
        bio = readln()
    }

    fun changePassword() {
        println("Введите текущий пароль:")
        val currentPassword = readln()

        if (currentPassword == password) {
            println("Введите новый пароль:")
            password = readln()
            println("Пароль изменён")
        } else {
            println("Неверный пароль")
        }
    }
}

fun main() {
    val user = User2(1, "user1", "test123", "user1@example.com")

    user.printInfo()
    user.editBio()
    user.changePassword()
    user.printInfo()
}