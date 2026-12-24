class Solution {
    Integer[][] memo;
    public int numDistinct(String s, String t) {
        memo = new Integer[s.length()][t.length()];
        return helper(s, 0, t, 0);
    }

    private int helper(String s, int i, String t, int j) {
        if(j == t.length()) {
            return 1;
        }

        if(i >= s.length() || j >= t.length()) {
            return 0;
        }

        if(memo[i][j] != null) {
            return memo[i][j];
        }

        int pick = 0;
        int notPick = 0;
        if(s.charAt(i) == t.charAt(j)) {
            pick = helper(s, i+1, t, j+1) + helper(s, i+1, t, j);
        } else {
            notPick = helper(s, i+1, t, j);
        }
        return memo[i][j] = pick + notPick;
    }
}
