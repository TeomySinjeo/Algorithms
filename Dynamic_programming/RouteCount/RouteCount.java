package Dynamic_programming.RouteCount;

import java.util.*;

public class RouteCount {

    public static long countRoutesDP(int vertices, int[][] adjMatrix, int start, int end) {
        long[] dp = new long[vertices];
        dp[start] = 1;

        for (int i = 0; i < vertices; i++) {
            if (dp[i] == 0) continue;

            for (int j = 0; j < vertices; j++) {
                if (adjMatrix[i][j] == 1) {
                    dp[j] += dp[i];
                }
            }
        }
        return dp[end];
    }

    public static void main(String[] args) {
        int[][] adjMatrix = {
                { 0, 1, 1, 0, 0, 0, 0 },
                { 0, 0, 1, 1, 1, 0, 0 },
                { 0, 0, 0, 1, 1, 0, 0 },
                { 0, 0, 0, 0, 0, 1, 1 },
                { 0, 0, 0, 0, 0, 1, 1 },
                { 0, 0, 0, 0, 0, 0, 1 },
                { 0, 0, 0, 0, 0, 0, 0 }
        };

        int startVertex = 0;
        int endVertex = 6;
        int vertices = 7;

        long routesDP = countRoutesDP(vertices, adjMatrix, startVertex, endVertex);
        System.out.println("Количество маршрутов: " + routesDP);

    }
}