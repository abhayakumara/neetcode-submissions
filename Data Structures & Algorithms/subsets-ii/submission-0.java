class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int index = 0;
        Arrays.sort(nums);
        helper(nums, new ArrayList<>(), index);
        return ans;
    }

    private void helper(int[] nums, List<Integer> cur, int index) {
        ans.add(new ArrayList<>(cur));
        for(int i=index; i<nums.length; i++) {
            if(i > index && nums[i] == nums[i-1]) {
                continue;
            }
            cur.add(nums[i]);
            helper(nums, cur, i+1);
            cur.remove(cur.size() - 1);
        }
    }
}
