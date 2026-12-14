class Solution {
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m =nums1.length, n = nums2.length;
        for(int a : nums1) {
            add(a);
        }

        for(int a : nums2) {
            add(a);
        }
        if((m+n) % 2 == 1) {
            return maxHeap.size() > minHeap.size() ? maxHeap.poll()/1.0 : minHeap.poll()/1.0;
        }

        return (maxHeap.poll() + minHeap.poll())/2.0;
    }

    private void add(int ele) {
        minHeap.offer(ele);
        maxHeap.offer(minHeap.poll());

        if(maxHeap.size() > minHeap.size()) {
            minHeap.offer(maxHeap.poll());
        }
    }
}
