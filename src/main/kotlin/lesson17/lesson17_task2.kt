package lesson17

class Ship(name: String, var averageSpeed: Double, var homePort: String) {
    var name: String = name
        set(value) {
            println("Нельзя изменить имя корабля на «$value».")
        }
}

fun main() {
    val ship = Ship("Северная звезда", 25.5, "Мурманск")

    println("Имя: ${ship.name}")
    println("Средняя скорость: ${ship.averageSpeed} узла")
    println("Порт приписки: ${ship.homePort}")

    ship.averageSpeed = 30.0
    ship.homePort = "Архангельск"
    println("Обновлённая скорость: ${ship.averageSpeed} узлов")
    println("Обновлённый порт приписки: ${ship.homePort}")

    ship.name = "Полярный ветер"
    println("Имя после попытки изменения: ${ship.name}")
}
