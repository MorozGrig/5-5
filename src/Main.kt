import kotlin.math.sqrt
import kotlin.math.abs

fun readDouble(prompt: String): Double {
    while (true) {
        print(prompt)
        val input = readLine()
        try {
            if (input == null) throw NumberFormatException("Пустой ввод")
            return input.toDouble()
        } catch (e: NumberFormatException) {
            println("Ошибка: введите корректное число.")
        }
    }
}

fun main() {
    println("Введите координаты треугольника:")

    val x1 = readDouble("x1: ")
    val y1 = readDouble("y1: ")
    val x2 = readDouble("x2: ")
    val y2 = readDouble("y2: ")
    val x3 = readDouble("x3: ")
    val y3 = readDouble("y3: ")

    val triangle = Triangle(Point(x1, y1), Point(x2, y2), Point(x3, y3))

    if (!triangle.isValid()) {
        println("Ошибка: введённые точки не образуют треугольник (лежат на одной прямой).")
        return
    }

    val center = triangle.incenter()
    val radius = triangle.inradius()

    println("Центр вписанной окружности: (${center.x}, ${center.y})")
    println("Радиус вписанной окружности: $radius")
}
