import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    print("Введіть трицифрове число: ")
    val n = scanner.nextInt()

    // Перевірка діапазону трицифрового числа
    if (n in 100..999) {
        val hundreds = n / 100
        val tens = (n / 10) % 10
        val units = n % 10

        val result = tens * 100 + hundreds * 10 + units
        println("Результат перестановки: $result")
    } else {
        println("Помилка: введено не трицифрове число!")
    }
}