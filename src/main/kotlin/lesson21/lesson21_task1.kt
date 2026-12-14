package lesson21

private const val LATIN_VOWELS = "aeiouAEIOU"

fun String.vowelCount(): Int {
    var count = 0

    for (letter in this) {
        if (letter in LATIN_VOWELS) {
            count++
        }
    }

    return count
}

fun main() {
    println("Гласных в hello: ${"hello".vowelCount()}")
    println("Гласных в AEIOU: ${"AEIOU".vowelCount()}")
    println("Гласных в Kotlin: ${"Kotlin".vowelCount()}")
    println("Гласных в пустой строке: ${"".vowelCount()}")
}
