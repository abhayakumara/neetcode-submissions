class Solution {
    // two fields are changing in recusrisive solution, 2D memo
    Integer[][] memo;
    int totalSum;
    public int findTargetSumWays(int[] nums, int target) {
        int start = 0, currentSum = 0;
        // index can go from 0 -> n-1
        // currentSum can go from -sum to +sum
        int n = nums.length;
        int sum = 0;
        for(int a : nums) sum+=a;
        this.totalSum = sum;
        //we have to cover the -sum to sum range in memo
        memo = new Integer[n+1][2*sum+1];
        // return helper(nums, target, start, currentSum);
        return helperMemo(nums, target, start, currentSum);
    }

    private int helper(int[] nums, int target, int index, int currentSum) {
        if(index == nums.length) {
            return currentSum == target ? 1 : 0;
        }
        return helper(nums, target, index+1, currentSum+nums[index]) + helper(nums, target, index+1, currentSum-nums[index]);
    }

    private int helperMemo(int[] nums, int target, int index, int currentSum) {
        if(index == nums.length) {
            return currentSum == target ? 1 : 0;
        }
        if(memo[index][currentSum + totalSum] != null) {
            return memo[index][currentSum + totalSum];
        }
        return memo[index][currentSum + totalSum] = helperMemo(nums, target, index+1, currentSum+nums[index]) + helperMemo(nums, target, index+1, currentSum-nums[index]);
    }
}
