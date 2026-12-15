class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        int index = 0;
        helper(nums, new ArrayList<>(), index);
        return ans;
    }

    private void helper(int[] nums, List<Integer> cur, int index) {
        if(index == nums.length) {
            ans.add(new ArrayList<>(cur));
            return;
        }

        cur.add(nums[index]);
        helper(nums, cur, index + 1);
        cur.remove(cur.size() - 1);
        helper(nums, cur, index + 1);
    }
}
