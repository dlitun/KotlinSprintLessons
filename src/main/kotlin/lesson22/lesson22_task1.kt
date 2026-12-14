package lesson22

class RegularBook(val title: String, val author: String)

data class DataBook(val title: String, val author: String)

fun main() {
    val title = "Капитанская дочка"
    val author = "Александр Пушкин"

    val firstRegularBook = RegularBook(title, author)
    val secondRegularBook = RegularBook(title, author)
    val firstDataBook = DataBook(title, author)
    val secondDataBook = DataBook(title, author)

    // У обычного класса без своего equals разные экземпляры не равны.
    println(firstRegularBook == secondRegularBook)

    // У data class сгенерированный equals сравнивает свойства конструктора.
    println(firstDataBook == secondDataBook)
}
