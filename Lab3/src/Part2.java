import java.util.Scanner;

public class Part2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введіть межі відрізка [a, b] для x : ");
        System.out.print("a = ");
        double a = parseInput(sc.nextLine());

        System.out.print("b = ");
        double b = parseInput(sc.nextLine());

        System.out.println("Введіть межі відрізка [c, d] для y:");
        System.out.print("c = ");
        double c = parseInput(sc.nextLine());

        System.out.print("d = ");
        double d = parseInput(sc.nextLine());

        int n = 8;
        // Крок = (кінець - початок) / (кількість точок - 1)
        double hx = (b - a) / (n - 1);
        double hy = (d - c) / (n - 1);

        // Вивід заголовка таблиці (значення x)
        System.out.printf("%-8s", "y \\ x");
        for (int i = 0; i < n; i++) {
            double x = a + i * hx;
            System.out.printf("%8.3f", x);
        }
        System.out.println(); // Перехід на новий рядок

        // Вкладені цикли для виводу значень y та самої функції
        for (int j = 0; j < n; j++) {
            double y = c + j * hy;
            System.out.printf("%-8.3f", y); // Вивід значення y зліва

            for (int i = 0; i < n; i++) {
                double x = a + i * hx;
                double u = Math.sin(x) + Math.cos(y);
                System.out.printf("%8.3f", u); // Вивід значення функції u
            }
            System.out.println(); // Новий рядок після кожного y
        }
    }

    // Допоміжний метод для розшифровки тексту в число (розуміє 'pi' та '/')
    private static double parseInput(String input) {
        input = input.trim().toLowerCase();
        input = input.replace("pi", String.valueOf(Math.PI));

        if (input.contains("/")) {
            String[] parts = input.split("/");
            double num = Double.parseDouble(parts[0].trim());
            double den = Double.parseDouble(parts[1].trim());
            return num / den;
        } else {
            return Double.parseDouble(input);
        }
    }
}