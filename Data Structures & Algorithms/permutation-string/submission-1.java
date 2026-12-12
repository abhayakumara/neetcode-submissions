class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] ss1 = new int[26];
        for(char ch : s1.toCharArray()) {
            ss1[ch - 'a']++;
        }

        int i=0, j=0, n = s2.length();
        int[] window = new int[26];

        while(j < n) {
            char ch = s2.charAt(j);
            window[ch - 'a']++;
            if(j - i + 1 == s1.length()) {
                if(check(ss1, window)) {
                    return true;
                }
                window[s2.charAt(i) - 'a']--;
                i++;
            }
            j++;
        }
        return false;
    }

    private boolean check(int[] w1, int[] w2) {
        for(int i=0; i<26; i++) {
            if(w1[i] != w2[i]) return false;
        }
        return true;
    }
}
