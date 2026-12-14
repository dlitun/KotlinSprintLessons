package lesson18

class Screen {
    fun drawCircle(x: Int, y: Int): String = "Круг в координатах ($x, $y)"
    fun drawCircle(x: Float, y: Float): String = "Круг в координатах ($x, $y)"

    fun drawSquare(x: Int, y: Int): String = "Квадрат в координатах ($x, $y)"
    fun drawSquare(x: Float, y: Float): String = "Квадрат в координатах ($x, $y)"

    fun drawPoint(x: Int, y: Int): String = "Точка в координатах ($x, $y)"
    fun drawPoint(x: Float, y: Float): String = "Точка в координатах ($x, $y)"
}

fun main() {
    val screen = Screen()

    println(screen.drawCircle(10, 20))
    println(screen.drawCircle(10.5f, 20.25f))
    println(screen.drawSquare(-5, 6))
    println(screen.drawSquare(-5.5f, 6.25f))
    println(screen.drawPoint(0, 0))
    println(screen.drawPoint(0.5f, -1.5f))
}
