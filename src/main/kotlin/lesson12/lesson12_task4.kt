package lesson12

class WeatherDayV4(dayTemperatureKelvin: Int, nightTemperatureKelvin: Int, precipitation: Boolean) {
    val dayTemperature: Int = dayTemperatureKelvin - 273
    val nightTemperature: Int = nightTemperatureKelvin - 273
    val hasPrecipitation: Boolean = precipitation

    init {
        val precipitationText = if (hasPrecipitation) "есть" else "нет"
        println("Дневная температура: $dayTemperature °C")
        println("Ночная температура: $nightTemperature °C")
        println("Осадки: $precipitationText")
    }
}

fun main() {
    println("Погода в пятницу:")
    WeatherDayV4(300, 288, true)
}
