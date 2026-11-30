package Dynamic_programming.BinarySequences;

import java.math.BigInteger;
import java.util.Scanner;

public class BinarySequences {

    public static BigInteger countSequencesArray(int n) {
        if (n == 0) return BigInteger.ONE;
        if (n == 1) return BigInteger.valueOf(2);
        if (n == 2) return BigInteger.valueOf(3);

        BigInteger[] dp = new BigInteger[n + 1];
        dp[1] = BigInteger.valueOf(2);
        dp[2] = BigInteger.valueOf(3);

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1].add(dp[i - 2]);
        }
        return dp[n];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите длину последовательности n: ");
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();

            if (n < 0) {
                System.out.println("Длина не может быть отрицательной");
            } else {
                BigInteger result = countSequencesArray(n);
                System.out.println("Количество последовательностей для n = " + n + ": " + result);
            }
        } else {
            System.out.println("Ошибка: введите целое число");
        }
        scanner.close();
    }
}