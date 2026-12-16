class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        helper2(nums, new ArrayList<>(), 0, target);
        return ans;
    }

    private void helper(int[] nums, List<Integer> cur, int index, int target) {
        if (target == 0) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        if (index >= nums.length)
            return;
        cur.add(nums[index]);
        helper(nums, cur, index + 1, target - nums[index]);
        cur.remove(cur.size() - 1);
        int newInd = index + 1;
        while (newInd < nums.length && nums[newInd] == nums[index]) {
            newInd++;
        }
        helper(nums, cur, newInd, target);
    }

    private void helper2(int[] nums, List<Integer> cur, int index, int target) {
        if (target < 0) {    
            return;
        }
        if(target == 0) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        for (int i = index; i < nums.length; i++) {
            if(i > index && nums[i] == nums[i-1]) continue;
            cur.add(nums[i]);
            helper2(nums, cur, i + 1, target - nums[i]);
            cur.remove(cur.size() - 1);
        }
    }
}
