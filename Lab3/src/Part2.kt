import java.util.Scanner
import kotlin.math.sin
import kotlin.math.cos
import kotlin.math.PI

fun main() {
    val sc = Scanner(System.`in`)

    println("Введіть межі відрізка [a, b] для x : ")
    print("a = ")
    val a = parseInput(sc.nextLine())

    print("b = ")
    val b = parseInput(sc.nextLine())

    println("Введіть межі відрізка [c, d] для y:")
    print("c = ")
    val c = parseInput(sc.nextLine())

    print("d = ")
    val d = parseInput(sc.nextLine())

    val n = 8
    val hx = (b - a) / (n - 1)
    val hy = (d - c) / (n - 1)

    // Вивід заголовка таблиці
    print("%-8s".format("y \\ x"))
    for (i in 0 until n) {
        val x = a + i * hx
        print("%8.3f".format(x))
    }
    println()

    // Вкладені цикли для розрахунку u(x, y)
    for (j in 0 until n) {
        val y = c + j * hy
        print("%-8.3f".format(y)) // Лівий стовпець (значення y)

        for (i in 0 until n) {
            val x = a + i * hx
            val u = sin(x) + cos(y)
            print("%8.3f".format(u)) // Значення в таблиці
        }
        println()
    }
}

// Допоміжна функція для розшифровки тексту в число
fun parseInput(input: String): Double {
    val parsedInput = input.trim().lowercase().replace("pi", PI.toString())

    return if ("/" in parsedInput) {
        val parts = parsedInput.split("/")
        parts[0].trim().toDouble() / parts[1].trim().toDouble()
    } else {
        parsedInput.toDouble()
    }
}