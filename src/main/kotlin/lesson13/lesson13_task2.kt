package lesson13

class ContactV2(
    val name: String,
    val phoneNumber: Long,
    val company: String? = null,
) {
    fun printInfo() {
        val companyName = if (company == null) "<не указано>" else company
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: $companyName")
    }
}

fun main() {
    val contact = ContactV2("Ростислав", 89123456789L)
    contact.printInfo()
}
