import java.util.Scanner;

public class Part1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ціле число A: ");
        int a = scanner.nextInt();
        System.out.print("Введіть ціле число B: ");
        int b = scanner.nextInt();

        double resA = a;
        double resB = b;

        if (a % 2 == 0 && b % 2 == 0) {
            resA = a / 2.0;
            resB = b / 2.0;
        } else if (a % 2 != 0 && b % 2 != 0) {
            double halfSum = (a + b) / 2.0;
            resA = halfSum;
            resB = halfSum;
        }

        System.out.println("Результат: A = " + resA + ", B = " + resB);
    }
}