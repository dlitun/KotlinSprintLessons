package lesson20

class KeyPlayer(val hasKey: Boolean)

fun main() {
    val checkDoor: (KeyPlayer) -> String = { player ->
        if (player.hasKey) "Игрок открыл дверь" else "Дверь заперта"
    }

    val playerWithKey = KeyPlayer(hasKey = true)
    val playerWithoutKey = KeyPlayer(hasKey = false)

    println(checkDoor(playerWithKey))
    println(checkDoor(playerWithoutKey))
}
