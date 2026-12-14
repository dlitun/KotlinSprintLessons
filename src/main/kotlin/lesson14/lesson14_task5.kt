package lesson14

open class Message(
    val id: Int,
    val author: String,
    val text: String,
)

class ChildMessage(
    id: Int,
    author: String,
    text: String,
    val parentMessageId: Int,
) : Message(id, author, text)

class Chat {
    private val messages = mutableListOf<Message>()
    private var nextId = 1

    fun addMessage(text: String, author: String): Int {
        val id = nextId++
        messages.add(Message(id, author, text))
        return id
    }

    fun addThreadMessage(text: String, author: String, parentMessageId: Int) {
        val parent = messages.find { it.id == parentMessageId }
        if (parent == null || parent is ChildMessage) {
            println("Ответ можно добавить только к существующему обычному сообщению.")
            return
        }

        messages.add(ChildMessage(nextId++, author, text, parentMessageId))
    }

    fun printChat() {
        val threads = messages.groupBy { message ->
            if (message is ChildMessage) message.parentMessageId else message.id
        }

        for (thread in threads.values) {
            for (message in thread) {
                val indent = if (message is ChildMessage) "\t" else ""
                println("$indent[${message.id}] ${message.author}: ${message.text}")
            }
        }
    }
}

fun main() {
    val chat = Chat()

    val firstMessageId = chat.addMessage("Всем привет!", "Алиса")
    val secondMessageId = chat.addMessage("Кто уже решил задачу?", "Борис")

    chat.addThreadMessage("Привет, Алиса!", "Вера", firstMessageId)
    chat.addThreadMessage("Я заканчиваю решение.", "Алиса", secondMessageId)
    chat.addThreadMessage("Рад тебя видеть!", "Глеб", firstMessageId)

    chat.printChat()
}
