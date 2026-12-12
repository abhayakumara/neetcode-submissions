class Solution {
    public int minEatingSpeed(int[] p, int h) {
        int s = 1, e = 0;

        for(int ele : p) {
            e = Math.max(e, ele);
        }
        int ans = e+1;
        while(s <= e) {
            int midRate = s + (e-s)/2;

            if(canEat(p, h, midRate)) {
                e = midRate - 1;
                ans = Math.min(ans, midRate);
            } else {
                s = midRate + 1;
            }
        }
        return ans;
    }

    private boolean canEat(int[] p, int h, int midRate) {
        long hours = 0;

        for(int pile : p) {
            hours+= (pile + midRate - 1)/midRate;
        }
        return hours <= h;
    }
}
