package lesson12

class WeatherDayV3(dayTemperatureKelvin: Int, nightTemperatureKelvin: Int, precipitation: Boolean) {
    val dayTemperature: Int = dayTemperatureKelvin - 273
    val nightTemperature: Int = nightTemperatureKelvin - 273
    val hasPrecipitation: Boolean = precipitation

    fun printWeather() {
        val precipitationText = if (hasPrecipitation) "есть" else "нет"
        println("Дневная температура: $dayTemperature °C")
        println("Ночная температура: $nightTemperature °C")
        println("Осадки: $precipitationText")
    }
}

fun main() {
    val thursday = WeatherDayV3(298, 289, false)

    println("Погода в четверг:")
    thursday.printWeather()
}
