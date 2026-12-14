package lesson14

open class CelestialBody(
    val name: String,
    val hasAtmosphere: Boolean,
    val canLand: Boolean,
)

class Satellite(
    name: String,
    hasAtmosphere: Boolean,
    canLand: Boolean,
) : CelestialBody(name, hasAtmosphere, canLand)

class Planet(
    name: String,
    hasAtmosphere: Boolean,
    canLand: Boolean,
    val satellites: List<Satellite> = emptyList(),
) : CelestialBody(name, hasAtmosphere, canLand)

fun main() {
    val phobos = Satellite("Фобос", hasAtmosphere = false, canLand = true)
    val deimos = Satellite("Деймос", hasAtmosphere = false, canLand = true)
    val mars = Planet("Марс", hasAtmosphere = true, canLand = true, satellites = listOf(phobos, deimos))

    println("Планета: ${mars.name}")
    println("Спутники:")
    for (satellite in mars.satellites) {
        println(satellite.name)
    }
}
