import java.util.Scanner;

public class Part1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть значення x : ");

        // Зчитуємо ввід як текст
        String input = sc.nextLine().trim().toLowerCase();

        // Замінюємо "pi" на числове значення Math.PI
        input = input.replace("pi", String.valueOf(Math.PI));

        double x = 0;
        // Перевіряємо, чи є знак ділення
        if (input.contains("/")) {
            String[] parts = input.split("/");
            double num = Double.parseDouble(parts[0].trim());
            double den = Double.parseDouble(parts[1].trim());
            x = num / den;
        } else {
            x = Double.parseDouble(input);
        }

        double eps = 0.00001; // Задана точність
        double term = x * x;  // Перший доданок (при k=1)
        double sum = 0.0;     // Початкова сума ряду
        int k = 1;            // Лічильник доданків

        // Цикл працює, поки доданок по модулю більший або рівний точності
        while (Math.abs(term) >= eps) {
            sum += term;
            k++;
            // Обчислення наступного доданка через рекурентне співвідношення
            term = -term * (4 * x * x) / ((2 * k) * (2 * k - 1));
        }

        // За фінальною формулою віднімаємо знайдену суму від 1
        double result = 1.0 - sum;
        // Обчислення за допомогою стандартної бібліотеки для порівняння
        double mathResult = Math.pow(Math.cos(x), 2);

        System.out.printf("Обчислене значення (ряд): %.5f\n", result);
        System.out.printf("Значення Math.cos^2(x):   %.5f\n", mathResult);
        System.out.println("Кількість доданків (k):   " + (k - 1));
    }
}