class Solution {
    public int[] findOrder(int numCourses, int[][] pre) {
        // BFS, indegree, Adj list
        List<List<Integer>> adj = new ArrayList<>();
        int n = numCourses;
        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indeg = new int[n];

        for(int[] p : pre) {
            adj.get(p[1]).add(p[0]);
            indeg[p[0]]++;
        }

        Deque<Integer> q = new ArrayDeque<>();
        for(int i=0; i<n; i++) {
            if(indeg[i] == 0) {
                q.offer(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()) {
            int polled = q.poll();
            ans.add(polled);
            for(int nei : adj.get(polled)) {
                indeg[nei]--;

                if(indeg[nei] == 0) {
                    q.offer(nei);
                }
            }
        }
        return ans.size() == n ? ans.stream().mapToInt(Integer::intValue).toArray() : new int[]{};
    }
}
