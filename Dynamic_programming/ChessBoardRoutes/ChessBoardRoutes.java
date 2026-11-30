package Dynamic_programming.ChessBoardRoutes;

import java.util.Scanner;

public class ChessBoardRoutes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество строк: ");
        int n = scanner.nextInt();
        System.out.print("Введите количество столбцов: ");
        int m = scanner.nextInt();

        if (n <= 0 || m <= 0) {
            System.out.println("Размеры доски должны быть положительными числами");
        } else {
            long result = countRoutes(n, m);
            System.out.println("\nКоличество маршрутов короля из левого верхнего в правый нижний угол: " + result);
        }

        scanner.close();
    }

    public static long countRoutes(int n, int m) {
        long[][] dp = new long[n][m];
        for (int j = 0; j < m; j++) {
            dp[0][j] = 1;
        }
        for (int i = 0; i < n; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = dp[i][j - 1] + dp[i - 1][j];
            }
        }

        return dp[n - 1][m - 1];
    }
}