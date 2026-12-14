package lesson15

interface Movable {
    fun move(destination: String)
}

interface PassengerCarrier {
    val maxPassengers: Int
    val currentPassengers: Int

    fun loadPassengers(count: Int)
    fun unloadPassengers(count: Int): Int
}

interface CargoCarrier {
    val maxCargoKg: Int
    val currentCargoKg: Int

    fun loadCargo(kilograms: Int)
    fun unloadCargo(kilograms: Int): Int
}

abstract class PassengerVehicle(final override val maxPassengers: Int) : Movable, PassengerCarrier {
    final override var currentPassengers = 0
        private set

    override fun loadPassengers(count: Int) {
        require(count in 1..(maxPassengers - currentPassengers)) { "Недопустимое количество пассажиров для посадки." }
        currentPassengers += count
    }

    override fun unloadPassengers(count: Int): Int {
        require(count in 1..currentPassengers) { "Недопустимое количество пассажиров для высадки." }
        currentPassengers -= count
        return count
    }
}

class Car : PassengerVehicle(3) {
    override fun move(destination: String) {
        println("Легковой автомобиль едет в $destination. Пассажиров: $currentPassengers.")
    }
}

class Truck : PassengerVehicle(1), CargoCarrier {
    override val maxCargoKg = 2000
    override var currentCargoKg = 0
        private set

    override fun loadCargo(kilograms: Int) {
        require(kilograms in 1..(maxCargoKg - currentCargoKg)) { "Недопустимый вес для погрузки." }
        currentCargoKg += kilograms
    }

    override fun unloadCargo(kilograms: Int): Int {
        require(kilograms in 1..currentCargoKg) { "Недопустимый вес для разгрузки." }
        currentCargoKg -= kilograms
        return kilograms
    }

    override fun move(destination: String) {
        println("Грузовик едет в $destination. Пассажиров: $currentPassengers, груз: $currentCargoKg кг.")
    }
}

fun main() {
    val firstCar = Car()
    val secondCar = Car()
    val truck = Truck()

    firstCar.loadPassengers(3)
    secondCar.loadPassengers(2)
    truck.loadPassengers(1)
    truck.loadCargo(truck.maxCargoKg)

    val destination = "пункт Б"
    firstCar.move(destination)
    secondCar.move(destination)
    truck.move(destination)

    val deliveredPassengers = firstCar.unloadPassengers(3) + secondCar.unloadPassengers(2) + truck.unloadPassengers(1)
    val deliveredCargoKg = truck.unloadCargo(truck.currentCargoKg)
    println("Доставлено пассажиров: $deliveredPassengers. Доставлено груза: $deliveredCargoKg кг.")
}
