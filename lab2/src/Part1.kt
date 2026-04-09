import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    print("Введіть ціле число A: ")
    val a = scanner.nextInt()
    print("Введіть ціле число B: ")
    val b = scanner.nextInt()

    var resA: Double = a.toDouble()
    var resB: Double = b.toDouble()

    if (a % 2 == 0 && b % 2 == 0) {
        resA = a / 2.0
        resB = b / 2.0
    } else if (a % 2 != 0 && b % 2 != 0) {
        val halfSum = (a + b) / 2.0
        resA = halfSum
        resB = halfSum
    }

    println("Результат: A = $resA, B = $resB")
}