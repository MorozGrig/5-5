import kotlin.math.abs
import kotlin.math.sqrt

class Triangle(val a: Point, val b: Point, val c: Point) {

    // Проверка, что точки не лежат на одной прямой (треугольник существует)
    fun isValid(): Boolean {
        // Используем площадь треугольника, если 0 - точки коллинеарны
        val area = a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y)
        return abs(area) > 1e-10
    }

    // Стороны треугольника
    fun sideLength(p1: Point, p2: Point): Double =
        sqrt((p1.x - p2.x).let { it * it } + (p1.y - p2.y).let { it * it })

    val sideA = sideLength(b, c) // сторона напротив точки A
    val sideB = sideLength(a, c) // напротив B
    val sideC = sideLength(a, b) // напротив C

    // Центр вписанной окружности (инцентр)
    fun incenter(): Point {
        val perimeter = sideA + sideB + sideC
        val x = (sideA * a.x + sideB * b.x + sideC * c.x) / perimeter
        val y = (sideA * a.y + sideB * b.y + sideC * c.y) / perimeter
        return Point(x, y)
    }

    // Радиус вписанной окружности
    fun inradius(): Double {
        val s = (sideA + sideB + sideC) / 2  // полупериметр
        val area = sqrt(s * (s - sideA) * (s - sideB) * (s - sideC))  // формула Герона
        return area / s
    }
}