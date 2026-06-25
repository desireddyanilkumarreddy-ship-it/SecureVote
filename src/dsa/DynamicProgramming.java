package dsa;

public class DynamicProgramming {

    // ==========================
    // 0/1 Knapsack
    // ==========================

    public int knapsack(int capacity,
                        int[] weights,
                        int[] values,
                        int n) {

        int[][] dp =
                new int[n + 1][capacity + 1];

        for (int i = 0; i <= n; i++) {

            for (int w = 0; w <= capacity; w++) {

                if (i == 0 || w == 0) {

                    dp[i][w] = 0;

                } else if (weights[i - 1] <= w) {

                    dp[i][w] =
                            Math.max(
                                    values[i - 1]
                                            + dp[i - 1][w - weights[i - 1]],
                                    dp[i - 1][w]);

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][capacity];
    }

    // ==========================
    // Coin Change
    // ==========================

    public int coinChange(int[] coins,
                          int amount) {

        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for (int coin : coins) {

            for (int i = coin;
                 i <= amount;
                 i++) {

                dp[i] += dp[i - coin];
            }
        }

        return dp[amount];
    }

    // ==========================
    // Longest Increasing Subsequence
    // ==========================

    public int lis(int[] arr) {

        int n = arr.length;

        int[] dp = new int[n];

        int max = 1;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (arr[i] > arr[j]
                        && dp[i] < dp[j] + 1) {

                    dp[i] = dp[j] + 1;
                }
            }

            max = Math.max(max, dp[i]);
        }

        return max;
    }

    // ==========================
    // Longest Common Subsequence
    // ==========================

    public int lcs(String s1,
                   String s2) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp =
                new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1)
                        == s2.charAt(j - 1)) {

                    dp[i][j] =
                            dp[i - 1][j - 1] + 1;

                } else {

                    dp[i][j] =
                            Math.max(
                                    dp[i - 1][j],
                                    dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    // ==========================
    // Edit Distance
    // ==========================

    public int editDistance(String s1,
                            String s2) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp =
                new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {

            for (int j = 0; j <= n; j++) {

                if (i == 0) {

                    dp[i][j] = j;

                } else if (j == 0) {

                    dp[i][j] = i;

                } else if (s1.charAt(i - 1)
                        == s2.charAt(j - 1)) {

                    dp[i][j] =
                            dp[i - 1][j - 1];

                } else {

                    dp[i][j] =
                            1 + Math.min(
                                    dp[i - 1][j - 1],
                                    Math.min(
                                            dp[i - 1][j],
                                            dp[i][j - 1]));
                }
            }
        }

        return dp[m][n];
    }
}