package lesson22

data class GalacticGuide(
    val name: String,
    val description: String,
    val eventDateTime: String,
    val distanceLightYears: Double,
)

fun main() {
    val alphaCentauri = GalacticGuide(
        name = "Альфа Центавра",
        description = "Звёздная система в созвездии Центавра. Расстояние указано для пары Альфа Центавра A и B.",
        eventDateTime = "нет данных",
        distanceLightYears = 4.37,
    )

    val (name, description, eventDateTime, distance) = alphaCentauri
    println("Название: $name")
    println("Описание: $description")
    println("Дата и время события: $eventDateTime")
    println("Расстояние от Земли: $distance светового года")
}
