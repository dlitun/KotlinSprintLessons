package lesson11

class User(
    val id: Int,
    var login: String,
    var password: String,
    var email: String,
)

fun main() {
    val user1 = User(1, "user1", "test123", "user1@example.com")
    val user2 = User(2, "user2", "test456", "user2@example.com")

    println("Пользователь 1: ${user1.id}, ${user1.login}, ${user1.password}, ${user1.email}")
    println("Пользователь 2: ${user2.id}, ${user2.login}, ${user2.password}, ${user2.email}")
}