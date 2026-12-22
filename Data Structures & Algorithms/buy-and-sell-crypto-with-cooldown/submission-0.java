class Solution {
    Integer[][] memo;
    public int maxProfit(int[] p) {
        memo = new Integer[p.length][2];
        return helper(p, 0, 1);
    }

    private int helper(int[] p, int index, int canBuy) {
        if(index >= p.length) {
            return 0;
        }

        if(memo[index][canBuy] != null) {
            return memo[index][canBuy];
        }

        if(canBuy == 1) {
            int buy = -p[index]+helper(p, index+1, 0);
            int skip = helper(p, index+1, 1);

            return memo[index][canBuy]=Math.max(buy, skip);
        } else {
            int coolDownDays = 1;
            int sell = p[index] + helper(p, index+1+coolDownDays,1);
            int hold = helper(p, index+1, 0);

            return memo[index][canBuy]= Math.max(sell, hold);
        }
    }
}
