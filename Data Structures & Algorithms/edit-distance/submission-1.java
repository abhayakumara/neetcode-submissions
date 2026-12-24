class Solution {
    Integer[][] memo;
    public int minDistance(String word1, String word2) {
        memo = new Integer[word1.length()][word2.length()];
        return helper(word1, 0, word2, 0);
    }

    private int helper(String s1, int i, String s2, int j) {
        if(i == s1.length()) {
            return s2.length() - j;
        }

        if(j == s2.length()) {
            return s1.length() - i;
        }

        if(i >= s1.length() || j >= s2.length()) {
            return 0;
        }

        if(memo[i][j] != null) {
            return memo[i][j];
        }

        if(s1.charAt(i) == s2.charAt(j)) {
            return memo[i][j] = helper(s1, i+1, s2, j+1);
        }

        return memo[i][j] = 1 + Math.min(helper(s1, i+1, s2, j), Math.min(helper(s1, i, s2, j+1), helper(s1, i+1, s2, j+1)));
    }
}
