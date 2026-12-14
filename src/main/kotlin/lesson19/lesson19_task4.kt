package lesson19

enum class Ammo(val damage: Int) {
    BLUE(5),
    GREEN(10),
    RED(20),
}

class Tank {
    private var currentAmmo: Ammo? = null

    fun load(ammo: Ammo) {
        currentAmmo = ammo
    }

    fun shoot() {
        val ammo = currentAmmo
        if (ammo == null) {
            println("Танк не заряжен.")
            return
        }

        println("Нанесённый урон: ${ammo.damage}")
    }
}

fun main() {
    val tank = Tank()
    tank.shoot()

    for (ammo in Ammo.entries) {
        tank.load(ammo)
        tank.shoot()
    }
}
