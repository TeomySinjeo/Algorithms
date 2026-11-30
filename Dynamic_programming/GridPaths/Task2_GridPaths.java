package Dynamic_programming.GridPaths;

public class Task2_GridPaths {
    public static void main(String[] args) {
        int n = 3;
        int m = 3;

        System.out.println("Задача 2: Поле " + n + "x" + m);
        System.out.println("Количество способов: " + countPaths(n, m));
    }

    public static long countPaths(int n, int m) {
        long[][] dp = new long[n][m];

        for (int i = 0; i < n; i++) dp[i][0] = 1;
        for (int j = 0; j < m; j++) dp[0][j] = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[n - 1][m - 1];
    }
}