class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        int open = n, closed = n;
        helper(open, closed, new StringBuilder());
        return ans;
    }

    private void helper(int open, int closed, StringBuilder cur) {
        if (open == 0 && closed == 0) {
            ans.add(cur.toString());
            return;
        }
        if (open > 0) {
            helper(open - 1, closed, cur.append("("));
            cur.deleteCharAt(cur.length() - 1);
        }
        if (closed > open) {
            helper(open, closed - 1, cur.append(")"));
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
