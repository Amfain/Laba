package Labs.lab7_1;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("roguelike-input.csv"));
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) lines.add(line);
        }
        reader.close();

        if (lines.isEmpty()) return;

        int n = lines.size();
        int m = lines.get(0).split(";").length;
        long[][] grid = new long[n][m];

        for (int i = 0; i < n; i++) {
            String[] parts = lines.get(i).split(";");
            for (int j = 0; j < m; j++) {
                grid[i][j] = Long.parseLong(parts[j].trim());
            }
        }

        long[][] dp = new long[n][m];
        dp[0][0] = grid[0][0];

        for (int i = 1; i < n; i++) dp[i][0] = dp[i - 1][0] + grid[i][0];
        for (int j = 1; j < m; j++) dp[0][j] = dp[0][j - 1] + grid[0][j];

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }

        StringBuilder path = new StringBuilder();
        int i = n - 1, j = m - 1;
        while (i > 0 || j > 0) {
            if (i > 0 && j > 0) {
                if (dp[i][j] == dp[i - 1][j] + grid[i][j]) {
                    path.append("D");
                    i--;
                } else {
                    path.append("R");
                    j--;
                }
            } else if (i > 0) {
                path.append("D");
                i--;
            } else {
                path.append("R");
                j--;
            }
        }
        path.reverse();

        BufferedWriter writer = new BufferedWriter(new FileWriter("roguelike-output.txt"));
        writer.write(dp[n - 1][m - 1] + "\n");
        writer.write(path.toString() + "\n");
        writer.close();
    }
}