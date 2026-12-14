class Solution {
    public int[] dailyTemperatures(int[] t) {
        int n = t.length;
        int[] ans = new int[n];

        Deque<Integer> st = new ArrayDeque<>();

        for(int i=n-1; i>=0; i--) {
            while(!st.isEmpty() && t[i] >= t[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()) {
                ans[i] = 0;
            } else {
                ans[i] = Math.abs(st.peek() - i);
            }
            st.push(i);
        }
        return ans;
    }
}
