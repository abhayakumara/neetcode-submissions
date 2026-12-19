class Solution {
    Boolean[][] memo;
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int a : nums) sum+=a;

        if((sum & 1) == 1) return false;

        sum/=2;
        memo = new Boolean[sum+1][n+1];
        return helperMemo(sum, nums, 0);
    }

    private boolean helper(int sum, int[] nums, int index) {
        if(sum == 0) {
            return true;
        }
        if(index >= nums.length) {
            return false;
        }

        return helper(sum - nums[index], nums, index + 1) || helper(sum, nums, index + 1);
    }

    private boolean helperMemo(int sum, int[] nums, int index) {
        if(sum == 0) {
            return true;
        }
        if(sum < 0) return false;
        if(index >= nums.length) {
            return false;
        }

        if(memo[sum][index] != null) {
            return memo[sum][index];
        }

        return memo[sum][index] = helperMemo(sum - nums[index], nums, index + 1) || helperMemo(sum, nums, index + 1);
    }
}
