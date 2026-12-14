package lesson13

class ContactV4(
    val name: String,
    val phoneNumber: Long,
    val company: String? = null,
) {
    fun printInfo() {
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: ${company ?: "<не указано>"}")
    }
}

fun main() {
    val contacts = mutableListOf<ContactV4>()

    while (true) {
        println("Введите имя контакта. Пустая строка завершит ввод:")
        val name = readlnOrNull()?.trim()
        if (name.isNullOrEmpty()) break

        println("Введите номер телефона:")
        val phoneInput = readlnOrNull()?.trim()
        if (phoneInput.isNullOrEmpty()) {
            println("Номер телефона не введён. Контакт не добавлен.")
            continue
        }

        val phoneNumber = phoneInput.toLongOrNull()
        if (phoneNumber == null) {
            println("Номер телефона должен быть целым числом. Контакт не добавлен.")
            continue
        }

        println("Введите компанию или оставьте поле пустым:")
        val company = readlnOrNull()?.trim()
        contacts.add(ContactV4(name, phoneNumber, if (company.isNullOrEmpty()) null else company))
    }

    println("Телефонная книга:")
    for (contact in contacts) {
        contact.printInfo()
    }
}
