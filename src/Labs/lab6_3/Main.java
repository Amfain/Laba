package Labs.lab6_3;

import java.util.Locale;
import java.util.Scanner;

import java.util.Scanner;

public class Main {

    static double f(double x) {
        return x * x - x + Math.sqrt(x);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double a = in.nextDouble();

        double lo = 0.0;
        double hi = 100001.0;
        double eps = 1e-8;   // точность: ширина отрезка, а не 10^-6!

        while (hi - lo > eps) {
            double mid = (lo + hi) / 2;
            if (f(mid) < a) {
                lo = mid;
            } else {
                hi = mid;
            }
        }

        System.out.printf("%.6f%n", (lo + hi) / 2);
    }
}

