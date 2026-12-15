class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    boolean[] used;
    public List<List<Integer>> permuteUnique(int[] nums) {
        used = new boolean[nums.length];
        Arrays.sort(nums);
        helper(nums, new ArrayList<>());
        return ans;
    }

    private void helper(int[] nums, List<Integer> cur) {
        if(cur.size() == nums.length) {
            ans.add(new ArrayList<>(cur));
            return;
        }

        for(int i=0; i<nums.length; i++) {
            if(used[i]) {
                continue;
            }
            if(i > 0 && nums[i] == nums[i-1] && !used[i-1]) {
                continue;
            }
            cur.add(nums[i]);
            used[i] = true;

            helper(nums, cur);

            cur.remove(cur.size() - 1);
            used[i] = false;
        }
    }
}