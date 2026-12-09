package lesson11

class ForumUser private constructor(
    val userId: Int,
    val userName: String,
) {
    class Builder {
        var userId: Int = 0
        var userName: String = ""

        fun build(): ForumUser {
            return ForumUser(userId, userName)
        }
    }
}

class ForumMessage private constructor(
    val authorId: Int,
    val message: String,
) {
    class Builder {
        var authorId: Int = 0
        var message: String = ""

        fun build(): ForumMessage {
            return ForumMessage(authorId, message)
        }
    }
}

class Forum {
    private val users = mutableListOf<ForumUser>()
    private val messages = mutableListOf<ForumMessage>()
    private var nextUserId = 1

    fun createNewUser(userName: String): ForumUser {
        val builder = ForumUser.Builder()
        builder.userId = nextUserId
        builder.userName = userName

        val user = builder.build()
        users.add(user)
        nextUserId += 1

        return user
    }

    fun createNewMessage(authorId: Int, message: String) {
        for (user in users) {
            if (user.userId == authorId) {
                val builder = ForumMessage.Builder()
                builder.authorId = authorId
                builder.message = message

                messages.add(builder.build())
                return
            }
        }

        println("Пользователь не найден")
    }

    fun printThread() {
        for (message in messages) {
            for (user in users) {
                if (user.userId == message.authorId) {
                    println("${user.userName}: ${message.message}")
                    break
                }
            }
        }
    }
}

fun main() {
    val forum = Forum()

    val user1 = forum.createNewUser("Дмитрий")
    val user2 = forum.createNewUser("Анна")

    forum.createNewMessage(user1.userId, "Всем привет!")
    forum.createNewMessage(user1.userId, "Кто идёт на встречу?")
    forum.createNewMessage(user2.userId, "Привет! Я иду.")
    forum.createNewMessage(user2.userId, "Во сколько встречаемся?")

    forum.printThread()
}