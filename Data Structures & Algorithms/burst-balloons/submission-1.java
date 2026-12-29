class Solution {
    Integer[][] memo;
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] padded = new int[n+2];
        padded[0] = 1;
        padded[padded.length - 1] = 1;

        for(int i=0; i<n; i++) {
            padded[i+1] = nums[i];
        }
        int left = 1, right = n; //indexes in padded array
        memo = new Integer[n+2][n+2];
        return helper(padded, left, right);
    }

    private int helper(int[] padded, int left, int right) {
        if(left > right) {
            return 0;
        }
        if(memo[left][right] != null) {
            return memo[left][right];
        }

        int maxCoins = 0;
        for(int k = left; k<=right; k++) {
            int curCoins = padded[k]*padded[left-1]*padded[right+1] + helper(padded, left, k-1)+ helper(padded, k+1, right);
            maxCoins= Math.max(maxCoins, curCoins);
        }
        return memo[left][right] = maxCoins;
    }
}
