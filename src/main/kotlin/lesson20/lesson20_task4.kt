package lesson20

fun main() {
    val items = listOf("Главная", "Профиль", "Настройки", "О приложении", "Выход")

    val clickActions: List<() -> Unit> = items.map { item ->
        { println("Нажат элемент $item") }
    }

    // Чётные позиции 2, 4 и далее имеют индексы 1, 3 и далее.
    for (index in 1 until clickActions.size step 2) {
        clickActions[index]()
    }
}
