import java.util.Scanner
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.PI
import kotlin.math.pow

fun main() {
    val sc = Scanner(System.`in`)
    print("Введіть значення x : ")

    // Зчитуємо текст і переводимо в нижній регістр
    val input = sc.nextLine().trim().lowercase()

    // Замінюємо "pi" на числове значення
    val parsedInput = input.replace("pi", PI.toString())

    // Розбираємо математичний вираз
    val x = if ("/" in parsedInput) {
        val parts = parsedInput.split("/")
        parts[0].trim().toDouble() / parts[1].trim().toDouble()
    } else {
        parsedInput.toDouble()
    }

    val eps = 0.00001
    var term = x * x
    var sum = 0.0
    var k = 1

    while (abs(term) >= eps) {
        sum += term
        k++
        term = -term * (4 * x * x) / ((2 * k) * (2 * k - 1))
    }

    val result = 1.0 - sum
    val mathResult = cos(x).pow(2)

    // Форматований вивід результатів
    println("Обчислене значення (ряд): ${"%.5f".format(result)}")
    println("Значення Math.cos^2(x):   ${"%.5f".format(mathResult)}")
    println("Кількість доданків (k):   ${k - 1}")
}