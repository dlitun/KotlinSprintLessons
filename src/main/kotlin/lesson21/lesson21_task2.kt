package lesson21

fun List<Int>.evenNumbersSum(): Int {
    var sum = 0

    for (number in this) {
        if (number % 2 == 0) {
            sum += number
        }
    }

    return sum
}

fun main() {
    println("Сумма чётных чисел: ${listOf(1, 2, 3, 4, 5, 6).evenNumbersSum()}")
    println("Сумма с отрицательными числами: ${listOf(-4, 0, 3, 2).evenNumbersSum()}")
    println("Сумма для пустого списка: ${emptyList<Int>().evenNumbersSum()}")
}
