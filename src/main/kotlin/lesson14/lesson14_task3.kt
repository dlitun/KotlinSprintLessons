package lesson14

import kotlin.math.PI

private const val BLACK = "чёрный"
private const val WHITE = "белый"

abstract class Figure(val color: String) {
    abstract fun calculateArea(): Double
    abstract fun calculatePerimeter(): Double
}

class Circle(color: String, private val radius: Double) : Figure(color) {
    override fun calculateArea(): Double = PI * radius * radius

    override fun calculatePerimeter(): Double = 2 * PI * radius
}

class Rectangle(
    color: String,
    private val width: Double,
    private val height: Double,
) : Figure(color) {
    override fun calculateArea(): Double = width * height

    override fun calculatePerimeter(): Double = 2 * (width + height)
}

fun main() {
    val figures: List<Figure> = listOf(
        Circle(BLACK, 5.0),
        Rectangle(BLACK, 4.0, 6.0),
        Circle(WHITE, 3.0),
        Rectangle(WHITE, 2.0, 8.0),
        Circle(BLACK, 7.0),
    )

    var blackPerimeterSum = 0.0
    var whiteAreaSum = 0.0

    for (figure in figures) {
        when (figure.color) {
            BLACK -> blackPerimeterSum += figure.calculatePerimeter()
            WHITE -> whiteAreaSum += figure.calculateArea()
        }
    }

    println("Сумма периметров чёрных фигур: $blackPerimeterSum")
    println("Сумма площадей белых фигур: $whiteAreaSum")
}
