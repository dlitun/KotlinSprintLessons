package lesson22

data class BookDetails(val title: String, val author: String, val year: Int)

fun main() {
    val book = BookDetails("Капитанская дочка", "Александр Пушкин", 1836)
    val (title, author, year) = book

    println("Название: $title")
    println("Автор: $author")
    println("Год: $year")
}
