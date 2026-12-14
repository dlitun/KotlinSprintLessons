package lesson19

class Spaceship {
    fun launch() {
        // TODO: Уточнить условия запуска и порядок взлёта.
        println("Запрошен взлёт корабля.")
    }

    fun land() {
        TODO("Логика посадки ещё не реализована")
    }

    fun shootAsteroid() {
        println("Корабль стреляет по астероиду.")
    }
}

fun main(args: Array<String>) {
    val ship = Spaceship()
    if (args.firstOrNull() == "land") ship.land()
    ship.launch()
    ship.shootAsteroid()
}
