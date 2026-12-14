package lesson13

class Contact(
    val name: String,
    val phoneNumber: Long,
    val company: String?,
) {
    fun printInfo() {
        val companyName = if (company == null) "не указана" else company
        println("Имя: $name")
        println("Телефон: $phoneNumber")
        println("Компания: $companyName")
    }
}

fun main() {
    val ivan = Contact("Иван", 89991234567L, null)
    val maria = Contact("Мария", 89997654321L, "Север")

    ivan.printInfo()
    println()
    maria.printInfo()
}
