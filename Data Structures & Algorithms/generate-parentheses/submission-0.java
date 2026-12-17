class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        int open = n, closed = n;
        helper(open, closed, "");
        return ans;
    }

    private void helper(int open, int closed, String cur) {
        if (open == 0 && closed == 0) {
            ans.add(cur);
            return;
        }
        if (open > 0) {
            helper(open - 1, closed, cur + "(");
        }
        if (closed > open) {
            helper(open, closed - 1, cur + ")");
        }
    }
}
