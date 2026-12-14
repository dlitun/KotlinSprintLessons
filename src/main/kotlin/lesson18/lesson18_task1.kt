package lesson18

class Order(val orderNumber: Int) {
    fun printOrderInfo(product: String) {
        println("Заказан товар: $product")
    }

    fun printOrderInfo(products: List<String>) {
        println("Заказаны следующие товары: ${products.joinToString(", ")}")
    }
}

fun main() {
    val singleOrder = Order(101)
    val multipleOrder = Order(102)

    singleOrder.printOrderInfo("Кофе")
    multipleOrder.printOrderInfo(listOf("Кофе", "Чай", "Сахар"))
}
