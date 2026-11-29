class Solution {
    public boolean validTree(int n, int[][] edges) {
        // if(edges.length > n-1) return false;
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }


        // undirected graph
        for(int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        // If I am able to visit all the nodes, that mean no cycle exists
        Set<Integer> vis = new HashSet<>();
        int currentNode = 0, parentNode = -1;

        if(!dfs(adj, vis, currentNode, parentNode)) {
            return false;
        }
        return vis.size() == n;
    }

    private boolean dfs(List<List<Integer>> adj, Set<Integer> vis, int node, int parent) {
        if(vis.contains(node)) {
            return false;
        }

        vis.add(node);

        for(int nei : adj.get(node)) {
            if(nei == parent) {
                continue;
            }
            if(!dfs(adj, vis, nei, node)) {
                return false;
            }
        }
        return true;
    }
}
