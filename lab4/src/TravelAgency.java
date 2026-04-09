import java.io.*;
import java.util.*;

// Клас даних (повинен підтримувати серіалізацію)
class TourRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String clientName;
    private String tourName;
    private int durationDays;
    private double cost;
    private boolean isPaid;

    public TourRecord(String clientName, String tourName, int durationDays, double cost, boolean isPaid) {
        this.clientName = clientName;
        this.tourName = tourName;
        this.durationDays = durationDays;
        this.cost = cost;
        this.isPaid = isPaid;
    }

    public String getTourName() { return tourName; }
    public double getCost() { return cost; }
    public boolean isPaid() { return isPaid; }
    public String getClientName() { return clientName; }

    // Метод для форматованого виводу у вигляді рядка таблиці
    public void printRow() {
        System.out.printf("| %-20s | %-15s | %-10d | %-10.2f | %-10s |\n",
                clientName, tourName, durationDays, cost, (isPaid ? "Так" : "Ні"));
    }
}

public class TravelAgency {
    private static final String FILE_NAME = "tours_java.dat";
    private static List<TourRecord> records = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile(); // Завантажуємо дані при старті

        while (true) {
            System.out.println("\n--- Туристична Агенція ---");
            System.out.println("1. Додати новий запис");
            System.out.println("2. Показати всі записи (таблиця)");
            System.out.println("3. Пошук та аналітика за назвою туру");
            System.out.println("4. Зберегти дані у файл");
            System.out.println("5. Очистити всі дані (видалити файл)");
            System.out.println("0. Вихід");
            System.out.print("Оберіть дію: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Очищення буфера після введення числа меню

            switch (choice) {
                case 1: addRecord(); break;
                case 2: printAllRecords(); break;
                case 3: searchAndAnalyze(); break;
                case 4: saveToFile(); break;
                case 5: clearData(); break;
                case 0:
                    saveToFile();
                    System.out.println("Роботу завершено.");
                    return;
                default: System.out.println("Невірний вибір!");
            }
        }
    }

    private static void addRecord() {
        System.out.print("Введіть ПІБ клієнта: ");
        String name = scanner.nextLine();

        System.out.print("Введіть назву туру: ");
        String tour = scanner.nextLine();

        System.out.print("Тривалість (днів): ");
        int duration = scanner.nextInt();

        System.out.print("Вартість: ");
        double cost = scanner.nextDouble();

        scanner.nextLine(); // Очищення буфера після введення вартості

        System.out.print("Чи оплачено? (так/ні): ");
        String paidInput = scanner.nextLine();
        // Використовуємо trim() щоб випадкові пробіли не ламали логіку
        boolean isPaid = paidInput.trim().equalsIgnoreCase("так");

        records.add(new TourRecord(name, tour, duration, cost, isPaid));
        System.out.println("Запис успішно додано!");
    }

    private static void printAllRecords() {
        if (records.isEmpty()) {
            System.out.println("Немає даних для відображення.");
            return;
        }
        System.out.println(String.format("%076d", 0).replace("0", "-"));
        System.out.printf("| %-20s | %-15s | %-10s | %-10s | %-10s |\n", "ПІБ Клієнта", "Назва туру", "Тривалість", "Вартість", "Оплачено");
        System.out.println(String.format("%076d", 0).replace("0", "-"));
        for (TourRecord record : records) {
            record.printRow();
        }
        System.out.println(String.format("%076d", 0).replace("0", "-"));
    }

    private static void searchAndAnalyze() {
        System.out.print("Введіть назву туру для пошуку: ");
        String searchTour = scanner.nextLine();

        int count = 0;
        double totalRevenue = 0;
        List<String> unpaidClients = new ArrayList<>();

        System.out.println("\n--- Результати для туру: " + searchTour + " ---");
        for (TourRecord record : records) {
            if (record.getTourName().equalsIgnoreCase(searchTour)) {
                count++;
                totalRevenue += record.getCost();
                if (!record.isPaid()) {
                    unpaidClients.add(record.getClientName());
                }
            }
        }

        if (count == 0) {
            System.out.println("Турів з такою назвою не знайдено.");
        } else {
            System.out.println("Кількість клієнтів: " + count);
            System.out.println("Загальна виручка: " + totalRevenue);
            System.out.println("Клієнти, що не оплатили тур:");
            if (unpaidClients.isEmpty()) {
                System.out.println("- Усі клієнти оплатили тур.");
            } else {
                for (String client : unpaidClients) {
                    System.out.println("- " + client);
                }
            }
        }
    }

    private static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(records);
            System.out.println("Дані збережено у файл " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Помилка збереження: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            records = (List<TourRecord>) ois.readObject();
            System.out.println("Дані завантажено з файлу.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Помилка завантаження: " + e.getMessage());
        }
    }

    // Новий метод для очищення даних
    private static void clearData() {
        System.out.print("Ви впевнені, що хочете видалити всі записи? (так/ні): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("так")) {
            records.clear(); // Очищаємо список в пам'яті
            saveToFile();    // Зберігаємо порожній список у файл (перезаписуємо його)
            System.out.println("Усі дані успішно видалено!");
        } else {
            System.out.println("Очищення скасовано.");
        }
    }
}