class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + countInverse(grid);
    }

    private int count(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;

        for (int j = 0; j < n; j++) {
            dp[m - 1][j] = grid[m - 1][j];
        }

        for (int i = m - 2; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                dp[i][j] = 1;

                if (j > 0 && j < n - 1) {
                    dp[i][j] += Math.min(
                        dp[i + 1][j],
                        Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1])
                    );
                }

                ans += dp[i][j] - 1;
            }
        }

        return ans;
    }

    private int countInverse(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;

        for (int j = 0; j < n; j++) {
            dp[0][j] = grid[0][j];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                dp[i][j] = 1;

                if (j > 0 && j < n - 1) {
                    dp[i][j] += Math.min(
                        dp[i - 1][j],
                        Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1])
                    );
                }

                ans += dp[i][j] - 1;
            }
        }

        return ans;
    }
}