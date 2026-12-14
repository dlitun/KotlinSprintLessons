package lesson19

enum class Category(private val displayName: String) {
    CLOTHES("Одежда"),
    STATIONERY("Канцелярские товары"),
    OTHER("Разное");

    fun getCategoryName(): String = displayName
}

class Product(val name: String, val id: Int, val category: Category) {
    fun printInfo() {
        println("Товар №$id: $name. Категория: ${category.getCategoryName()}.")
    }
}

fun main() {
    val shirt = Product("Футболка", 101, Category.CLOTHES)
    val notebook = Product("Тетрадь", 102, Category.STATIONERY)
    val mug = Product("Кружка", 103, Category.OTHER)

    shirt.printInfo()
    notebook.printInfo()
    mug.printInfo()
}
