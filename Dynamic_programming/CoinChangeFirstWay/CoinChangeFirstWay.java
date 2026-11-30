package Dynamic_programming.CoinChangeFirstWay;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoinChangeFirstWay {

    public static void solveCoinChange(int[] coins, int targetSum) {
        int[] dp = new int[targetSum + 1];

        List<List<Integer>> paths = new ArrayList<>();

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 0; i <= targetSum; i++) {
            paths.add(new ArrayList<>());
        }

        for (int i = 1; i <= targetSum; i++) {
            for (int coin : coins) {
                if (i >= coin && dp[i - coin] != Integer.MAX_VALUE) {
                    if (dp[i - coin] + 1 < dp[i]) {
                        dp[i] = dp[i - coin] + 1;

                        List<Integer> newPath = new ArrayList<>(paths.get(i - coin));
                        newPath.add(coin);
                        paths.set(i, newPath);
                    }
                }
            }
        }

        if (dp[targetSum] == Integer.MAX_VALUE) {
            System.out.println("Сумму " + targetSum + " невозможно набрать этими монетами");
        } else {
            System.out.println("Минимальное количество банкнот: " + dp[targetSum]);
            System.out.println("Способ размена: " + paths.get(targetSum));
        }
    }

    public static void main(String[] args) {
        int[] coins1 = {10, 60, 100};
        int target1 = 120;
        System.out.println("Тест 1");
        System.out.println("Номиналы: " + Arrays.toString(coins1) + ", Сумма: " + target1);
        solveCoinChange(coins1, target1);
        System.out.println();

        int[] coins2 = {60, 100};
        int target2 = 120;
        System.out.println("Тест 2");
        System.out.println("Номиналы: " + Arrays.toString(coins2) + ", Сумма: " + target2);
        solveCoinChange(coins2, target2);
        System.out.println();

        int[] coins3 = {2, 4};
        int target3 = 7;
        System.out.println("Тест 3(невозможный)");
        System.out.println("Номиналы: " + Arrays.toString(coins3) + ", Сумма: " + target3);
        solveCoinChange(coins3, target3);
    }
}