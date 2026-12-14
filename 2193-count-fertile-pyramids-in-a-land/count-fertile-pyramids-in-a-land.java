class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;

        int[][] dp = new int[n][m];
        int[][] inverseDp = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
            Arrays.fill(inverseDp[i], -1);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    count += dfs(grid, dp, i, j) - 1;
                    count += inverseDfs(grid, inverseDp, i, j) - 1;
                }
            }
        }

        return count;
    }

    public int dfs(int[][] grid, int[][] dp, int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return 0;
        }

        if (grid[i][j] == 0) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int left = dfs(grid, dp, i+1, j-1);
        int mid = dfs(grid, dp, i+1, j);
        int right = dfs(grid, dp, i+1, j+1);

        dp[i][j] = 1 + Math.min(left, Math.min(mid, right));

        return dp[i][j];
    }
    public int inverseDfs(int[][] grid, int[][] dp, int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return 0;
        }

        if (grid[i][j] == 0) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int left = inverseDfs(grid, dp, i-1, j-1);
        int mid = inverseDfs(grid, dp, i-1, j);
        int right = inverseDfs(grid, dp, i-1, j+1);
        dp[i][j] = 1 + Math.min(left, Math.min(mid, right));
        return dp[i][j];
    }
}