class Solution {
    public int maxAreaOfIsland(int[][] g) {
        int m = g.length, n = g[0].length;
        int max = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 1) {
                    max = Math.max(max, dfs(g, i, j, m, n));
                }
            }
        }
        return max;
    }

    private int dfs(int[][] g, int i, int j, int m, int n) {
        if (!(i >= 0 && j >= 0 && i < m && j < n && g[i][j] == 1)) {
            return 0;
        }
        g[i][j] = 0;
        return 1 + dfs(g, i + 1, j, m, n) + dfs(g, i, j + 1, m, n) + dfs(g, i - 1, j, m, n)
            + dfs(g, i, j - 1, m, n);
    }
}
