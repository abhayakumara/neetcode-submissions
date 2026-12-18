class Solution {
    PriorityQueue<Integer> maxHeap;
    public int lastStoneWeight(int[] stones) {
        maxHeap = new PriorityQueue<>((a, b) -> b - a);

        for(int s : stones) {
            maxHeap.offer(s);
        }

        while(maxHeap.size() >= 2) {
            int s1 = maxHeap.poll();
            int s2 = maxHeap.poll();

            if(s1 == s2) continue;
            maxHeap.offer(Math.abs(s1 - s2));
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }
}
