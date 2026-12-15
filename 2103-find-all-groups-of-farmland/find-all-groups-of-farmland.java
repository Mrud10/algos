class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];
        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    int[] bounds = {i, j, i, j};
                    dfs(land, visited, i, j, bounds);
                    ans.add(bounds);
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    public void dfs(int[][] land, boolean[][] visited,
                    int i, int j, int[] bounds) {

        if (i < 0 || j < 0 || i >= land.length ||
            j >= land[0].length || visited[i][j] ||
            land[i][j] == 0) {
            return;
        }

        visited[i][j] = true;

        bounds[2] = Math.max(bounds[2], i);
        bounds[3] = Math.max(bounds[3], j);

        dfs(land, visited, i + 1, j, bounds);
        dfs(land, visited, i - 1, j, bounds);
        dfs(land, visited, i, j + 1, bounds);
        dfs(land, visited, i, j - 1, bounds);
    }
}