class Solution {
    public int[][] merge(int[][] in) {
        Arrays.sort(in, (a, b) -> a[0] - b[0]);
        int[] temp = in[0];
        List<int[]> ans = new ArrayList<>();
        for (int i = 1; i < in.length; i++) {
            int[] cur = in[i];
            // mergable
            if (cur[0] <= temp[1]) {
                temp[0] = Math.min(temp[0], cur[0]);
                temp[1] = Math.max(temp[1], cur[1]);
            } else {
                ans.add(temp);
                temp = cur;
            }
        }
        ans.add(temp);
        return ans.toArray(new int[ans.size()][]);
    }
}
