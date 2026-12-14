package lesson22

class RegularBookV2(val title: String, val author: String)

data class DataBookV2(val title: String, val author: String)

fun main() {
    val title = "Капитанская дочка"
    val author = "Александр Пушкин"
    val regularBook = RegularBookV2(title, author)
    val dataBook = DataBookV2(title, author)

    // Стандартный toString() выводит имя класса и хеш-код.
    println(regularBook)

    // Сгенерированный toString() показывает свойства первичного конструктора.
    println(dataBook)
}
