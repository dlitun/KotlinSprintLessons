package lesson15

abstract class Product(
    val name: String,
    val stock: Int,
)

interface AccessorySearch {
    fun searchAccessories()
}

class Instrument(name: String, stock: Int) : Product(name, stock), AccessorySearch {
    override fun searchAccessories() {
        println("Выполняется поиск")
    }
}

class Accessory(name: String, stock: Int) : Product(name, stock)

fun main() {
    val guitar = Instrument("Акустическая гитара", 5)
    val strings = Accessory("Гитарные струны", 25)

    println("${guitar.name} — на складе ${guitar.stock} шт.")
    guitar.searchAccessories()
    println("${strings.name} — на складе ${strings.stock} шт.")
}
