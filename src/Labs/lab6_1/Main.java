package Labs.lab6_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int m = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int q = 0; q < m; q++) {
            int x = sc.nextInt();
            out.append(closest(a, x)).append(q + 1 < m ? " " : "\n");
        }
        System.out.print(out);
    }

    static int closest(int[] a, int x) {
        int left = 0, right = a.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (a[mid] == x) return a[mid];
            if (a[mid] < x) left = mid + 1;
            else right = mid - 1;
        }


        if (left >= a.length) return a[right];
        if (right < 0) return a[left];
        long dl = (long) x - a[right];
        long dr = (long) a[left] - x;
        return dl <= dr ? a[right] : a[left];
    }
}

