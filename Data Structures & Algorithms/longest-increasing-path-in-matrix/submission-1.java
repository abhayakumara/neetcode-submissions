class Solution {
    int max = -1;
    Integer[][] memo;
    public int longestIncreasingPath(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        // DFS, 4 directions
        memo = new Integer[m][n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                max = Math.max(max, dfs(mat, i, j));
            }
        }
        return max;
    }

    private int dfs(int[][] mat, int i, int j) {
        int m = mat.length, n = mat[0].length;
        int up = 0, down = 0, left = 0, right = 0;
        if(memo[i][j] != null) {
            return memo[i][j];
        }
        if(i > 0 && mat[i-1][j] > mat[i][j]) {
            up = dfs(mat, i-1, j);
        }

        if(i < m-1 && mat[i+1][j] > mat[i][j]) {
            down = dfs(mat, i+1, j);
        }


        if(j > 0 && mat[i][j-1] > mat[i][j]) {
            left = dfs(mat, i, j-1);
        }

        if(j < n-1 && mat[i][j+1] > mat[i][j]) {
            right = dfs(mat, i, j+1);
        }
        return memo[i][j] = 1 + Math.max(Math.max(up, down), Math.max(left, right));
    }
}
