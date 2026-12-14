package lesson14

open class Liner(
    val name: String,
    open val speed: Int = 28,
    open val passengerCapacity: Int = 3000,
    open val cargoCapacity: Int = 1500,
) {
    fun printInfo() {
        println("$name: скорость $speed узлов, пассажировместимость $passengerCapacity чел., грузоподъёмность $cargoCapacity т.")
    }
}

class CargoShip(name: String) : Liner(name) {
    override val speed = 20
    override val passengerCapacity = 60
    override val cargoCapacity = 20_000
}

class Icebreaker(name: String) : Liner(name) {
    override val speed = 16
    override val passengerCapacity = 200

    fun breakIce() {
        println("$name колет лёд.")
    }
}

fun main() {
    val liner = Liner("Мечта океана")
    val cargoShip = CargoShip("Стальной кит")
    val icebreaker = Icebreaker("Полярная звезда")

    liner.printInfo()
    cargoShip.printInfo()
    icebreaker.printInfo()
    icebreaker.breakIce()
}
