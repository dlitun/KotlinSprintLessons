package lesson12

private const val KELVIN_OFFSET = 273

class WeatherDayV3(dayTemperatureKelvin: Int, nightTemperatureKelvin: Int, precipitation: Boolean) {
    val dayTemperature: Int = dayTemperatureKelvin - KELVIN_OFFSET
    val nightTemperature: Int = nightTemperatureKelvin - KELVIN_OFFSET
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
