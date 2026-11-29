class Solution {
    Boolean dp[];
    public boolean wordBreak(String s, List<String> wordDict) {
        // keep breaking s and check every possibility in dict
        Set<String> set = new HashSet<String>(wordDict);
        int index = 0;
        dp = new Boolean[s.length() + 1];
        // return dfs(s, set, index);
        return dfsMemo(s, set, index);
    }

    private boolean dfs(String s, Set<String> set, int index) {
        if(index == s.length()) return true;

        for(int i=index + 1; i<=s.length(); i++) {
            if(set.contains(s.substring(index, i)) && dfs(s, set, i)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfsMemo(String s, Set<String> set, int index) {
        if(index == s.length()) return true;
        if(dp[index] != null) return dp[index];
        for(int i=index + 1; i<=s.length(); i++) {
            if(set.contains(s.substring(index, i)) && dfsMemo(s, set, i)) {
                return dp[index] = true;
                
            }
        }
        return dp[index] = false;
    }
}
