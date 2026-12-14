package lesson15

abstract class ForumUser(val username: String) {
    fun readForum() {
        println("$username читает форум.")
    }

    fun writeMessage(message: String) {
        println("$username пишет: $message")
    }
}

class RegularUser(username: String) : ForumUser(username)

class Admin(username: String) : ForumUser(username) {
    fun deleteMessage(messageId: Int) {
        println("Администратор $username удаляет сообщение №$messageId.")
    }

    fun deleteUser(user: RegularUser) {
        println("Администратор $username удаляет пользователя ${user.username}.")
    }
}

fun main() {
    val user = RegularUser("Иван")
    val admin = Admin("Алиса")

    user.readForum()
    user.writeMessage("Всем привет!")

    admin.readForum()
    admin.writeMessage("Пожалуйста, соблюдайте правила форума.")
    admin.deleteMessage(42)
    admin.deleteUser(user)
}
