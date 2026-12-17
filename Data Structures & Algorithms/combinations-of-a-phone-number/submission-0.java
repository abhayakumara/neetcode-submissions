class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        int index = 0;
        if(digits.isEmpty()) return ans;
        helper(digits, map, index, "");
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
}
