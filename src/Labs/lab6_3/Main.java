package Labs.lab6_3;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        double a = scanner.nextDouble();

        double left = 1.0;
        double right = a;
        double eps = 1e-7;

        while (right - left > eps) {
            double mid = (left + right) / 2.0;
            double value = mid * mid - mid + Math.sqrt(mid);

            if (value < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        double answer = (left + right) / 2.0;
        System.out.printf(Locale.US, "%.9f%n", answer);
    }
}
