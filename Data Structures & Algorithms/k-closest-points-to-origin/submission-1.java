class Solution {
    public int[][] kClosest(int[][] points, int k) {
        var maxHeap = new PriorityQueue<int[]>((a, b) -> Integer.compare(b[2], a[2]));

        for(int[] p : points) {
            maxHeap.offer(new int[]{p[0], p[1], p[0]*p[0] + p[1]*p[1]});

            if(maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] ans = new int[k][2];

        int i=0;
        while(!maxHeap.isEmpty()) {
            int[] polled = maxHeap.poll();
            ans[i][0] = polled[0];
            ans[i][1] = polled[1];
            i++;
        }
        return ans;

    }
}
