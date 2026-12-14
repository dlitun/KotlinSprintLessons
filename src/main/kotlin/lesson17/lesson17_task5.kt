package lesson17

class User(login: String, password: String) {
    var login: String = login
        set(value) {
            field = value
            println("Логин успешно изменён на «$value».")
        }

    var password: String = password
        get() = "*".repeat(field.length)
        set(_) {
            println("Вы не можете изменить пароль")
        }
}

fun main() {
    val user = User("ivan", "учебный-пароль")

    println("Логин: ${user.login}")
    println("Пароль: ${user.password}")

    user.login = "ivan_new"
    user.password = "другой"

    println("Текущий логин: ${user.login}")
    println("Пароль после попытки изменения: ${user.password}")
}
