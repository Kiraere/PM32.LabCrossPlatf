import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    print("Введіть сторону a: ")
    val a = scanner.nextDouble()
    print("Введіть сторону b: ")
    val b = scanner.nextDouble()

    // Перевірка на додатні значення
    if (a > 0 && b > 0) {
        val s = a * b
        val p = 2 * (a + b)

        println("Площа S = $s")
        println("Периметр P = $p")
    } else {
        println("Помилка: сторони прямокутника мають бути більшими за нуль.")
    }
}