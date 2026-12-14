package lesson13

class ContactV5(
    val name: String,
    val phoneNumber: Long,
    val company: String? = null,
) {
    fun printInfo() {
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: ${company ?: "<не указано>"}")
    }
}

fun main() {
    println("Введите имя:")
    val name = readlnOrNull() ?: return

    println("Введите номер телефона:")
    val phoneInput = readlnOrNull().orEmpty()
    val phoneNumber = try {
        if (phoneInput.any { it !in '0'..'9' }) {
            throw NumberFormatException("Номер телефона должен состоять из цифр.")
        }
        phoneInput.toLong()
    } catch (exception: NumberFormatException) {
        println("Ошибка: ${exception::class.simpleName}")
        return
    }

    val contact = ContactV5(name, phoneNumber)
    contact.printInfo()
}
