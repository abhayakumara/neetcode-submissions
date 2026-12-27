class Solution {
    Boolean[][] memo;
    public boolean isInterleave(String s1, String s2, String s3) {
        int l1= s1.length(), l2 = s2.length(), l3 = s3.length();

        if(l1+l2 != l3) return false;
        // if LCS of s1 with s3 is same as s1's length && LCS of s2 with s3 is same as s2's length, then we can say true
        memo = new Boolean[l1+1][l2+1];
        return helper(s1, s2, s3, 0, 0);
    }

    private boolean helper(String s1, String s2, String s3, int i, int j) {
        if(i == s1.length() && j == s2.length()) {
            return true;
        }
        if(i > s1.length() || j > s2.length()) {
            return false;
        }

        if(memo[i][j] != null) {
            return memo[i][j];
        }

        int k = i+j;

        boolean first = false, second = false;

        if(i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            first = helper(s1, s2, s3, i+1, j);
        }

        if(j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            second = helper(s1, s2, s3, i, j+1);
        }

        return memo[i][j] = first || second;
    }

    private int lcs(String word1, String word2) {
        return lcs(word1, 0, word2, 0);
    }

    //pick or not pick
    private int lcs(String s1, int i, String s2, int j) {
        if(i >= s1.length()) return 0;
        if(j >= s2.length()) return 0;

        int pick = 0, notPick = 0;
        if(s1.charAt(i) == s2.charAt(j)) {
            pick = 1 + lcs(s1, i+1, s2, j+1);
        } else {
            notPick = lcs(s1, i, s2, j+1);
        }

        return Math.max(pick, notPick);
    }
}
