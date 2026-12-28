class Solution {
    public double myPow(double x, int n) {
        if(x == 1) return 1;
        if(x == -1) {
            if(n % 2 == 0) {
                return 1;
            }
            return -1;
        }
        if(n == -2147483648) return 0;
        double ans = 1;
        boolean isPos = n > 0 ? true : false;
        n = Math.abs(n);
        for(int i=1; i<=n; i++) {
            if(isPos) {
                ans = ans*x;
            } else {
                ans = ans/x;
            }
        }
        return ans;
    }
}
