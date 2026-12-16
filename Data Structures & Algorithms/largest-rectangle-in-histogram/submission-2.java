class Solution {
    public int largestRectangleArea(int[] h) {
        Deque<Integer> st = new ArrayDeque<>();
        int n = h.length;
        int[] left = new int[n];
        int[] right = new int[n];

        for(int i=0; i<n; i++) {
            while(!st.isEmpty() && h[i] <= h[st.peek()]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        for(int i=n-1; i>=0; i--) {
            while(!st.isEmpty() && h[i] <= h[st.peek()]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        int ans = 0;
        for(int i=0; i<n; i++) {
            ans = Math.max(ans, (right[i] - left[i] - 1) * h[i]);
        }
        return ans;
    }
}
