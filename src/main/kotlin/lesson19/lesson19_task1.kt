package lesson19

enum class Fish(val displayName: String) {
    GUPPY("Гуппи"),
    ANGELFISH("Скалярия"),
    GOLDFISH("Золотая рыбка"),
    SIAMESE_FIGHTING_FISH("Петушок"),
}

fun main() {
    println("В аквариум можно добавить следующих рыб:")
    for (fish in Fish.entries) {
        println("- ${fish.displayName}")
    }
}
