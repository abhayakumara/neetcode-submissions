class Solution {
    List<List<String>> ans = new ArrayList<>();
    public List<List<String>> partition(String s) {
        int index = 0;
        helper(s, new ArrayList<String>(), index);
        return ans;
    }

    private void helper(String s, List<String> cur, int index) {
        if(index >= s.length()) {
            ans.add(new ArrayList<>(cur));
            return;
        }

        for(int i=index; i<s.length(); i++) {
            String subString = s.substring(index, i+1);
            if(isPali(subString)) {
                cur.add(subString);
                helper(s, cur, i+1);
                cur.remove(cur.size() - 1);
            }
        }
    }

    private boolean isPali(String s) {
        var sb = new StringBuilder(s);
        return sb.toString().equals(sb.reverse().toString());
    }
}
