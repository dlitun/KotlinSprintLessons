package lesson18

abstract class Box {
    abstract fun calculateSurfaceArea(): Double
}

class RectangularBox(
    private val length: Double,
    private val width: Double,
    private val height: Double,
) : Box() {
    override fun calculateSurfaceArea(): Double =
        2 * (length * width + length * height + width * height)
}

class CubeBox(private val edge: Double) : Box() {
    override fun calculateSurfaceArea(): Double = 6 * edge * edge
}

fun main() {
    val rectangularBox: Box = RectangularBox(2.0, 3.0, 4.0)
    val cubeBox: Box = CubeBox(3.0)

    println("Площадь поверхности прямоугольной коробки: ${rectangularBox.calculateSurfaceArea()}")
    println("Площадь поверхности куба: ${cubeBox.calculateSurfaceArea()}")
}
