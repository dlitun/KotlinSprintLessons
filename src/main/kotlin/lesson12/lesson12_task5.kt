package lesson12

import kotlin.random.Random

class WeatherDayV5(
    val dayTemperature: Int,
    val nightTemperature: Int,
    val hasPrecipitation: Boolean,
)

fun main() {
    val daysInMonth = 30
    val monthWeather = mutableListOf<WeatherDayV5>()

    for (day in 1..daysInMonth) {
        val dayTemperature = Random.nextInt(7, 37)
        val nightTemperature = Random.nextInt(-3, 27)
        val hasPrecipitation = Random.nextBoolean()
        monthWeather.add(WeatherDayV5(dayTemperature, nightTemperature, hasPrecipitation))
    }

    val dayTemperatures = monthWeather.map { it.dayTemperature }
    val nightTemperatures = monthWeather.map { it.nightTemperature }
    val daysWithPrecipitation = monthWeather.count { it.hasPrecipitation }
    val averageDayTemperature = dayTemperatures.average()
    val averageNightTemperature = nightTemperatures.average()

    println("Статистика погоды за месяц:")
    println("Средняя дневная температура: ${"%.1f".format(averageDayTemperature)} °C")
    println("Средняя ночная температура: ${"%.1f".format(averageNightTemperature)} °C")
    println("Дней с осадками: $daysWithPrecipitation из $daysInMonth")
}
