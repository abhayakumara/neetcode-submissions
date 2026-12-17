class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        int index = 0;
        if(digits.isEmpty()) return ans;
        // helper(digits, map, index, "");
        helper2(digits, map, index, new StringBuilder());
        return ans;
    }

    private void helper(String digits, String[] map, int index, String cur) {
        if(index >= digits.length()) {
            ans.add(cur);
            return;
        }

        String mapped = map[digits.charAt(index) - '0'];
        for(int i=0; i<mapped.length(); i++) {
            cur+=mapped.charAt(i);
            helper(digits, map, index+1, cur);
            cur = cur.substring(0, cur.length()-1);
        }
    }

    private void helper2(String digits, String[] map, int index, StringBuilder cur) {
        if(index >= digits.length()) {
            ans.add(cur.toString());
            return;
        }

        String mapped = map[digits.charAt(index) - '0'];
        for(int i=0; i<mapped.length(); i++) {
            cur.append(mapped.charAt(i));
            helper2(digits, map, index+1, cur);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
