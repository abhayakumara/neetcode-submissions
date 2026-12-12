class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();

        int i=0, j= 0;
        int index = 0;
        while(j < n) {
            while(!dq.isEmpty() && nums[j] >= nums[dq.peekLast()]) {
                dq.removeLast();
            }
            dq.addLast(j);
            while(!dq.isEmpty() && i > dq.peekFirst()) {
                    dq.removeFirst();
                }
            if(j - i + 1 == k && !dq.isEmpty()) {
                ans[index++] = nums[dq.peekFirst()];
                i++;
            }
            j++;
        }
        return ans;
    }
}
