class Solution {
    public int eraseOverlapIntervals(int[][] in) {
        int n = in.length;
        Arrays.sort(in , (a, b) -> Integer.compare(a[1], b[1]));

        int prevValidEnd = in[0][1];
        int removed = 0; // increment when non-overlap is found to remove it

        for(int i=1; i<n; i++) {
            int currStart = in[i][0];

            if(currStart < prevValidEnd) {
                removed++;
            } else {
                prevValidEnd = in[i][1];
            }
        }
        return removed;
    }
}
