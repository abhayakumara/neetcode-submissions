class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for(int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        int ans = 0;

        Set<Integer> vis = new HashSet<>();

        for (int node = 0; node < n; node++) {
            if (vis.contains(node)) {
                continue;
            }
            ans++;
            dfs(adj, vis, node);
        }
        return ans;
    }

    private void dfs(List<List<Integer>> adj, Set<Integer> vis, int node) {
        if (vis.contains(node))
            return;

        vis.add(node);
        for (int nei : adj.get(node)) {
            dfs(adj, vis, nei);
        }
    }
}
