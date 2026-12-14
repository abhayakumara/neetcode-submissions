class Solution {
    public int findDuplicate(int[] nums) {
        // n+1
        // negative marking algo

        for(int i=0; i<nums.length; i++) {
            int index = Math.abs(nums[i]) - 1;

            if(nums[index] < 0) {
                return Math.abs(nums[i]);
            }
            nums[index]*=-1;
        }
        return -1;
    }
}
