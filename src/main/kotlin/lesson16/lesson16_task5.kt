package lesson16

class Player(
    private val name: String,
    private var health: Int,
    private var attackPower: Int,
) {
    init {
        require(health > 0) { "Начальное здоровье должно быть положительным." }
    }

    fun takeDamage(damage: Int) {
        require(damage > 0) { "Урон должен быть положительным." }
        if (health == 0) return

        if (damage >= health) {
            die()
        } else {
            health -= damage
            println("$name получает урон: $damage. Здоровье: $health.")
        }
    }

    fun heal(amount: Int) {
        if (health == 0) {
            println("$name не может лечиться после гибели.")
            return
        }

        require(amount in 1..(Int.MAX_VALUE - health)) { "Недопустимое количество здоровья для лечения." }
        health += amount
        println("$name восстанавливает $amount здоровья. Здоровье: $health.")
    }

    private fun die() {
        health = 0
        attackPower = 0
        println("$name погибает.")
    }

    fun printStatus() {
        println("$name. Здоровье: $health. Сила удара: $attackPower.")
    }
}

fun main() {
    val player = Player("Витязь", 50, 10)

    player.takeDamage(20)
    player.heal(10)
    player.takeDamage(15)
    player.heal(5)
    player.takeDamage(30)
    player.heal(5)
    player.printStatus()
}
