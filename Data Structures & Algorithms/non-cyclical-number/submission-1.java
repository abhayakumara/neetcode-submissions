class Solution {
    public boolean isHappy(int n) {
        int slow = n, fast = n;
        while (true) {
            slow = sq(slow);
            fast = sq(sq(fast));

            if (slow == 1 || fast == 1) {
                return true;
            }
            
            if (slow == fast) {
                return false;
            }
            
        }
    }

    private int sq(int n) {
        int ans = 0;
        while (n > 0) {
            int rem = n % 10;
            ans += rem * rem;
            n /= 10;
        }
        return ans;
    }
}
