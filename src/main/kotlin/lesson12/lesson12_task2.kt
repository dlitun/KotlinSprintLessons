package lesson12

class WeatherDayV2(
    val dayTemperature: Int,
    val nightTemperature: Int,
    val hasPrecipitation: Boolean,
) {
    fun printWeather() {
        val precipitation = if (hasPrecipitation) "есть" else "нет"
        println("Дневная температура: $dayTemperature °C")
        println("Ночная температура: $nightTemperature °C")
        println("Осадки: $precipitation")
    }
}

fun main() {
    val wednesday = WeatherDayV2(28, 17, true)

    println("Погода в среду:")
    wednesday.printWeather()
}
