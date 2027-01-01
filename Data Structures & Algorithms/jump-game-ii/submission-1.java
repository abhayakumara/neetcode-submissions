class Solution {
    Integer[] memo;
    public int jump(int[] nums) {
        int index = 0;
        memo = new Integer[nums.length];
        return helper(nums, index);
    }

    private int helper(int[] nums, int index) {
        if(index >= nums.length - 1) return 0;

        if(nums[index] == 0) {
            return Integer.MAX_VALUE;
        }
        if(memo[index] != null) {
            return memo[index];
        }
        int min = Integer.MAX_VALUE;
        for(int i=index+1; i<=Math.min(index+nums[index], nums.length-1); i++) {
            int next = helper(nums, i);

            if(next != Integer.MAX_VALUE) {
                min = Math.min(next+1, min);
            }
        }
        return memo[index] = min;
    }
}
