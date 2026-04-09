import java.util.*;

public class Part2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Нерівність: x^2 / (ax + b) < c");

        System.out.print("Введіть a: ");
        double a = sc.nextDouble();
        System.out.print("Введіть b: ");
        double b = sc.nextDouble();
        System.out.print("Введіть c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            if (b == 0) {
                System.out.println("Помилка: ділення на нуль!");
            } else {
                double val = c * b;
                if (val > 0) {
                    double root = Math.sqrt(val);
                    System.out.printf("x ∈ (-%.2f, %.2f)\n", root, root);
                } else {
                    System.out.println("Розв'язків немає");
                }
            }
            return;
        }

        double xDenom = -b / a;
        double D = (a * c) * (a * c) + 4 * b * c;

        List<Double> points = new ArrayList<>();
        points.add(xDenom);

        if (D > 0) {
            points.add((a * c - Math.sqrt(D)) / 2);
            points.add((a * c + Math.sqrt(D)) / 2);
        } else if (D == 0) {
            points.add((a * c) / 2);
        }

        Collections.sort(points);
        System.out.print("Розв'язок: ");

        // Перевірка інтервалів
        double[] testPoints = new double[points.size() + 1];
        testPoints[0] = points.get(0) - 1;
        for (int i = 0; i < points.size() - 1; i++) {
            testPoints[i+1] = (points.get(i) + points.get(i+1)) / 2;
        }
        testPoints[testPoints.length - 1] = points.get(points.size() - 1) + 1;

        boolean found = false;
        for (int i = 0; i < testPoints.length; i++) {
            double x = testPoints[i];
            if ( (x*x / (a*x + b)) < c ) {
                found = true;
                String left = (i == 0) ? "-∞" : String.format("%.2f", points.get(i-1));
                String right = (i == points.size()) ? "+∞" : String.format("%.2f", points.get(i));
                System.out.printf("(%s, %s) ", left, right);
            }
        }
        if (!found) System.out.println("порожня множина");
        System.out.println();
    }
}