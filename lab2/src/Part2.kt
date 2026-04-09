import java.util.*
import kotlin.math.*

fun main() {
    val sc = Scanner(System.`in`)
    println("Нерівність: x^2 / (ax + b) < c")

    print("Введіть a: ")
    val a = sc.nextDouble()
    print("Введіть b: ")
    val b = sc.nextDouble()
    print("Введіть c: ")
    val c = sc.nextDouble()

    if (a == 0.0) {
        if (b == 0.0) {
            println("Ділення на нуль")
        } else {
            val limit = c * b
            if (limit > 0) println("x ∈ (-${sqrt(limit)}, ${sqrt(limit)})")
            else println("Немає розв'язків")
        }
        return
    }

    val xDenom = -b / a
    val D = (a * c).pow(2) + 4 * b * c
    val points = mutableListOf<Double>(xDenom)

    if (D > 0) {
        points.add((a * c - sqrt(D)) / 2)
        points.add((a * c + sqrt(D)) / 2)
    } else if (D == 0.0) {
        points.add((a * c) / 2)
    }

    points.sort()

    val intervals = mutableListOf<String>()
    val testPoints = mutableListOf<Double>()

    testPoints.add(points.first() - 1.0)
    for (i in 0 until points.size - 1) {
        testPoints.add((points[i] + points[i + 1]) / 2.0)
    }
    testPoints.add(points.last() + 1.0)

    for (i in testPoints.indices) {
        val x = testPoints[i]
        if (x * x / (a * x + b) < c) {
            val start = if (i == 0) "-∞" else "%.2f".format(points[i - 1])
            val end = if (i == points.size) "+∞" else "%.2f".format(points[i])
            intervals.add("($start, $end)")
        }
    }

    println("Розв'язок: x ∈ ${intervals.joinToString(" ∪ ")}")
}