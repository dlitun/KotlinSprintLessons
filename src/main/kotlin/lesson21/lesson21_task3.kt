package lesson21

class Player(val name: String, val currentHealth: Int, val maxHealth: Int)

fun Player.isHealthy(): Boolean = currentHealth == maxHealth

fun main() {
    val healthyPlayer = Player("Витязь", currentHealth = 100, maxHealth = 100)
    val injuredPlayer = Player("Лучник", currentHealth = 75, maxHealth = 100)

    println("${healthyPlayer.name}. Полное здоровье: ${healthyPlayer.isHealthy()}")
    println("${injuredPlayer.name}. Полное здоровье: ${injuredPlayer.isHealthy()}")
}
