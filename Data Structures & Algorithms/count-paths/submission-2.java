class Solution {
    Integer[][] memo;
    public int uniquePaths(int m, int n) {
        memo = new Integer[m+1][n+1];
        // return helper(0, 0, m, n);
        return helperMemo(0, 0, m, n);
    }

    private int helper(int r, int c, int m, int n) {
        if(r == m-1 && c == n-1) {
            return 1;
        }
        if(r >= m || c >= n) return 0;
        return helper(r+1, c, m, n) + helper(r, c+1, m, n);
    }

    private int helperMemo(int r, int c, int m, int n) {
        if(r == m-1 && c == n-1) {
            return 1;
        }
        if(r >= m || c >= n) return 0;

        if(memo[r][c] != null) {
            return memo[r][c];
        }
        return memo[r][c] = helperMemo(r+1, c, m, n) + helperMemo(r, c+1, m, n);
    }
}
