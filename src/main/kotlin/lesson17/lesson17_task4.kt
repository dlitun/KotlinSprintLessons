package lesson17

class Parcel(val trackingNumber: String, location: String) {
    var movementCount: Int = 0
        private set

    var location: String = location
        set(value) {
            field = value
            movementCount++
        }
}

fun main() {
    val parcel = Parcel("AB123456789RU", "Москва")
    println("Посылка: ${parcel.trackingNumber}")
    println("${parcel.location}: перемещений ${parcel.movementCount}")

    parcel.location = "Тверь"
    println("${parcel.location}: перемещений ${parcel.movementCount}")

    parcel.location = "Санкт-Петербург"
    println("${parcel.location}: перемещений ${parcel.movementCount}")
}
