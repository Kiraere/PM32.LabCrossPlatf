import java.util.Scanner;

public class Part2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть трицифрове число: ");
        int n = scanner.nextInt();

        // Перевірка: число має бути від 100 до 999 (трицифрове)
        if (n >= 100 && n <= 999) {
            int hundreds = n / 100;
            int tens = (n / 10) % 10;
            int units = n % 10;

            int result = tens * 100 + hundreds * 10 + units;
            System.out.println("Результат перестановки: " + result);
        } else {
            System.out.println("Помилка: введено не трицифрове число!");
        }
    }
}