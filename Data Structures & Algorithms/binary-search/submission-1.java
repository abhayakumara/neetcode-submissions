class Solution {
    public int search(int[] nums, int t) {
        return bs(nums, t, 0, nums.length - 1);
    }

    private int bs(int[] nums, int t, int s, int e) {
        if(s > e) return -1;

        int mid = s + (e-s)/2;
        if(nums[mid] == t) return mid;
        else if(nums[mid] > t) return bs(nums, t, s, mid - 1);
        else return bs(nums, t, mid+1, e);
    }
}
