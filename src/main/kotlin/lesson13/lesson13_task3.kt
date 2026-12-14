package lesson13

class ContactV3(
    val name: String,
    val phoneNumber: Long,
    val company: String? = null,
)

fun main() {
    val contacts = listOf(
        ContactV3("Иван", 89123456780L, "Север"),
        ContactV3("Мария", 89990001122L, null),
        ContactV3("Ростислав", 89553336644L, "null"),
        ContactV3("Анна", 89998887766L, "Вектор"),
        ContactV3("Олег", 89887775544L, null),
    )

    println("Компании в телефонной книге:")
    for (contact in contacts) {
        val company = contact.company
        if (company != null) {
            println(company)
        }
    }
}
