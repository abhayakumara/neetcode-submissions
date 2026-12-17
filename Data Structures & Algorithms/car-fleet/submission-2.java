class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Deque<Double> st = new ArrayDeque<>();
        int n = speed.length;
        int[][] cars = new int[n][2];
        for(int i=0; i<n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        for(int[] car : cars) {
            double time = (double) (target - car[0])/car[1];
            if(st.isEmpty() || time > st.peek()) {
                st.push(time);
            }
        }
        return st.size();
    }
}
