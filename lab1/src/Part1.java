import java.util.Scanner;

public class Part1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть сторону a: ");
        double a = scanner.nextDouble();
        System.out.print("Введіть сторону b: ");
        double b = scanner.nextDouble();

        // Перевірка: сторони мають бути більшими за 0
        if (a > 0 && b > 0) {
            double s = a * b;
            double p = 2 * (a + b);

            System.out.println("Площа S = " + s);
            System.out.println("Периметр P = " + p);
        } else {
            System.out.println("Помилка: сторони прямокутника не можуть бути від'ємними або дорівнювати нулю.");
        }
    }
}