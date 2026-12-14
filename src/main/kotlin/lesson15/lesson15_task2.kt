package lesson15

abstract class WeatherStationStats {
    abstract fun describe(): String
}

class Temperature(private val celsius: Double) : WeatherStationStats() {
    override fun describe(): String = "Температура: $celsius °C"
}

class PrecipitationAmount(private val millimeters: Double) : WeatherStationStats() {
    override fun describe(): String = "Количество осадков: $millimeters мм"
}

class WeatherServer {
    fun send(stats: WeatherStationStats) {
        println("Отправка данных на сервер. ${stats.describe()}")
    }
}

fun main() {
    val server = WeatherServer()
    val temperature = Temperature(21.8)
    val precipitation = PrecipitationAmount(5.4)

    server.send(temperature)
    server.send(precipitation)
}
