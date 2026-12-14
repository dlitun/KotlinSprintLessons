package lesson12

class WeatherDay {
    var dayTemperature = 0
    var nightTemperature = 0
    var hasPrecipitation = false

    fun printWeather() {
        val precipitation = if (hasPrecipitation) "есть" else "нет"
        println("Дневная температура: $dayTemperature °C")
        println("Ночная температура: $nightTemperature °C")
        println("Осадки: $precipitation")
    }
}

fun main() {
    val monday = WeatherDay()
    monday.dayTemperature = 22
    monday.nightTemperature = 14
    monday.hasPrecipitation = true

    val tuesday = WeatherDay()
    tuesday.dayTemperature = 25
    tuesday.nightTemperature = 16
    tuesday.hasPrecipitation = false

    println("Погода в понедельник:")
    monday.printWeather()

    println()
    println("Погода во вторник:")
    tuesday.printWeather()
}
