class Solution {
    Integer[] memo;
    public int minCostClimbingStairs(int[] cost) {
        memo = new Integer[cost.length + 1];
        return Math.min(dfs2(cost, 0), dfs2(cost, 1));
    }

    private int dfs(int[] cost, int start) {
        if (start >= cost.length) {
            return 0;
        }

        return cost[start] + Math.min(dfs(cost, start + 1), dfs(cost, start + 2));
    }

    private int dfs2(int[] cost, int start) {
        if (start >= cost.length) {
            return 0;
        }
        if (memo[start] != null) {
            return memo[start];
        }
        memo[start] = cost[start] + Math.min(dfs2(cost, start + 1), dfs2(cost, start + 2));
        return memo[start];
    }
}
