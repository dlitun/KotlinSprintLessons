package lesson16

class Order(private val orderNumber: Int, private var status: String) {
    fun requestStatusChange(newStatus: String) {
        println("Менеджеру отправлена заявка на изменение статуса заказа №$orderNumber.")
        changeStatus(newStatus)
    }

    private fun changeStatus(newStatus: String) {
        status = newStatus
    }

    fun printInfo() {
        println("Заказ №$orderNumber. Статус: $status.")
    }
}

fun main() {
    val order = Order(1001, "В обработке")

    order.printInfo()
    order.requestStatusChange("Отправлен")
    order.printInfo()
}
