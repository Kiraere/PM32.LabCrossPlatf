import java.io.*
import java.util.Scanner

// Data class автоматично генерує getters, setters та toString. Імплементуємо Serializable
data class TourRecordKt(
    val clientName: String,
    val tourName: String,
    val durationDays: Int,
    val cost: Double,
    val isPaid: Boolean
) : Serializable {
    fun printRow() {
        val paidStr = if (isPaid) "Так" else "Ні"
        System.out.printf("| %-20s | %-15s | %-10d | %-10.2f | %-10s |\n",
            clientName, tourName, durationDays, cost, paidStr)
    }
}

const val FILE_NAME_KT = "tours_kotlin.dat"
var recordsKt = mutableListOf<TourRecordKt>()
val scannerKt = Scanner(System.`in`)

fun main() {
    loadFromFileKt()

    while (true) {
        println("\n--- Туристична Агенція (Kotlin) ---")
        println("1. Додати новий запис")
        println("2. Показати всі записи (таблиця)")
        println("3. Пошук та аналітика за назвою туру")
        println("4. Зберегти дані у файл")
        println("5. Очистити всі дані (видалити файл)")
        println("0. Вихід")
        print("Оберіть дію: ")

        when (scannerKt.nextInt()) {
            1 -> { scannerKt.nextLine(); addRecordKt() }
            2 -> printAllRecordsKt()
            3 -> { scannerKt.nextLine(); searchAndAnalyzeKt() }
            4 -> saveToFileKt()
            5 -> { scannerKt.nextLine(); clearDataKt() }
            0 -> {
                saveToFileKt()
                println("Роботу завершено.")
                return
            }
            else -> println("Невірний вибір!")
        }
    }
}

fun addRecordKt() {
    print("Введіть ПІБ клієнта: ")
    val name = scannerKt.nextLine()

    print("Введіть назву туру: ")
    val tour = scannerKt.nextLine()

    print("Тривалість (днів): ")
    val duration = scannerKt.nextInt()

    print("Вартість: ")
    val cost = scannerKt.nextDouble()

    scannerKt.nextLine() // Очищення буфера після введення вартості

    print("Чи оплачено? (так/ні): ")
    val paidInput = scannerKt.nextLine()
    // Використовуємо trim() щоб випадкові пробіли не ламали логіку
    val isPaid = paidInput.trim().equals("так", ignoreCase = true)

    recordsKt.add(TourRecordKt(name, tour, duration, cost, isPaid))
    println("Запис успішно додано!")
}

fun printAllRecordsKt() {
    if (recordsKt.isEmpty()) {
        println("Немає даних для відображення.")
        return
    }
    val separator = "-".repeat(76)
    println(separator)
    System.out.printf("| %-20s | %-15s | %-10s | %-10s | %-10s |\n", "ПІБ Клієнта", "Назва туру", "Тривалість", "Вартість", "Оплачено")
    println(separator)
    recordsKt.forEach { it.printRow() }
    println(separator)
}

fun searchAndAnalyzeKt() {
    print("Введіть назву туру для пошуку: ")
    val searchTour = scannerKt.nextLine()

    // Використання функціонального програмування Kotlin для фільтрації
    val filteredRecords = recordsKt.filter { it.tourName.equals(searchTour, ignoreCase = true) }

    if (filteredRecords.isEmpty()) {
        println("Турів з такою назвою не знайдено.")
        return
    }

    val count = filteredRecords.size
    val totalRevenue = filteredRecords.sumOf { it.cost }
    val unpaidClients = filteredRecords.filter { !it.isPaid }.map { it.clientName }

    println("\n--- Результати для туру: $searchTour ---")
    println("Кількість клієнтів: $count")
    println("Загальна виручка: $totalRevenue")
    println("Клієнти, що не оплатили тур:")
    if (unpaidClients.isEmpty()) {
        println("- Усі клієнти оплатили тур.")
    } else {
        unpaidClients.forEach { println("- $it") }
    }
}

fun saveToFileKt() {
    try {
        ObjectOutputStream(FileOutputStream(FILE_NAME_KT)).use { it.writeObject(recordsKt) }
        println("Дані збережено у файл $FILE_NAME_KT")
    } catch (e: Exception) {
        println("Помилка збереження: ${e.message}")
    }
}

@Suppress("UNCHECKED_CAST")
fun loadFromFileKt() {
    val file = File(FILE_NAME_KT)
    if (!file.exists()) return

    try {
        ObjectInputStream(FileInputStream(file)).use {
            recordsKt = it.readObject() as MutableList<TourRecordKt>
        }
        println("Дані завантажено з файлу.")
    } catch (e: Exception) {
        println("Помилка завантаження: ${e.message}")
    }
}

// Нова функція для очищення даних
fun clearDataKt() {
    print("Ви впевнені, що хочете видалити всі записи? (так/ні): ")
    val confirm = scannerKt.nextLine().trim()

    if (confirm.equals("так", ignoreCase = true)) {
        recordsKt.clear() // Очищаємо список в пам'яті
        saveToFileKt()    // Зберігаємо порожній список у файл
        println("Усі дані успішно видалено!")
    } else {
        println("Очищення скасовано.")
    }
}