package lesson20

class Player(val name: String, var currentHealth: Int, val maxHealth: Int)

fun main() {
    val healPotion: (Player) -> Unit = { player ->
        player.currentHealth = player.maxHealth
    }

    val player = Player("Витязь", currentHealth = 40, maxHealth = 100)
    println("${player.name}. Здоровье до лечения: ${player.currentHealth}/${player.maxHealth}")

    healPotion(player)

    println("Здоровье после лечения: ${player.currentHealth}/${player.maxHealth}")
}
