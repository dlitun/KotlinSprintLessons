package lesson14

open class LinerV2(
    val name: String,
    open val speed: Int = 28,
    open val passengerCapacity: Int = 3000,
    open val cargoCapacity: Int = 1500,
) {
    fun printInfo() {
        println("$name: скорость $speed узлов, пассажировместимость $passengerCapacity чел., грузоподъёмность $cargoCapacity т.")
    }

    open fun loadCargo() {
        println("$name выдвигает горизонтальный трап со шкафута.")
    }
}

class CargoShipV2(name: String) : LinerV2(name) {
    override val speed = 20
    override val passengerCapacity = 60
    override val cargoCapacity = 20_000

    override fun loadCargo() {
        println("$name активирует погрузочный кран.")
    }
}

class IcebreakerV2(name: String) : LinerV2(name) {
    override val speed = 16
    override val passengerCapacity = 200

    override fun loadCargo() {
        println("$name открывает ворота со стороны кормы.")
    }

    fun breakIce() {
        println("$name колет лёд.")
    }
}

fun main() {
    val liner = LinerV2("Мечта океана")
    val cargoShip = CargoShipV2("Стальной кит")
    val icebreaker = IcebreakerV2("Полярная звезда")

    liner.printInfo()
    liner.loadCargo()

    cargoShip.printInfo()
    cargoShip.loadCargo()

    icebreaker.printInfo()
    icebreaker.loadCargo()
    icebreaker.breakIce()
}
