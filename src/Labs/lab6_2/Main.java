package Labs.lab6_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long n = scanner.nextLong();
        long w = scanner.nextLong();
        long h = scanner.nextLong();

        long left = 0;
        long right = n * Math.max(w, h);

        while (right - left > 1) {
            long mid = left + (right - left) / 2;

            if (canFit(mid, n, w, h)) {
                right = mid;
            } else {
                left = mid;
            }
        }

        System.out.println(right);
    }

    private static boolean canFit(long side, long n, long w, long h) {
        long diplomasPerRow = side / w;
        if (diplomasPerRow == 0) {
            return false;
        }

        long availableRows = side / h;
        long requiredRows = (n + diplomasPerRow - 1) / diplomasPerRow;

        return availableRows >= requiredRows;
    }
}
