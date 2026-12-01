class Solution {
    public int[][] insert(int[][] in, int[] newIn) {
        int i=0;
        int n = in.length;
        List<int[]> ans = new ArrayList<>();

        while(i < n) {
            int[] cur = in[i];
            if(cur[1] < newIn[0]) {
                ans.add(cur);
                i++;
            } else {
                break;
            }
        }
        //merge logic
        while(i < n) {
            int[] cur = in[i];
            if(newIn[0] <= cur[1] && newIn[1] >= cur[0]) {
                newIn[0] = Math.min(newIn[0], cur[0]);
                newIn[1] = Math.max(newIn[1], cur[1]);
                i++;
            } else {
                break;
            }
        }
        ans.add(newIn);

        while(i <n) {
            ans.add(in[i]);
            i++;
        }
        return ans.toArray(new int[ans.size()][2]);
    }
}
