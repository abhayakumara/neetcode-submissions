class Solution {
    int m, n;
    public int orangesRotting(int[][] g) {
        m = g.length;
        n = g[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int fresh = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 1) {
                    fresh++;
                } else if (g[i][j] == 2) {
                    q.offer(new int[] {i, j});
                }
            }
        }
        int ans = 0;
        int[] dirx = {0, 0, -1, 1};
        int[] diry = {-1, 1, 0, 0};
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for (int level = 0; level < size; level++) {
                int[] rotton = q.poll();
                int x = rotton[0];
                int y = rotton[1];

                for (int i = 0; i < 4; i++) {
                    int nx = x + dirx[i];
                    int ny = y + diry[i];
                    if (nx >= 0 && ny >= 0 && nx < m && ny < n && g[nx][ny] == 1) {
                        g[nx][ny] = 2;
                        fresh--;
                        q.offer(new int[] {nx, ny});
                    }
                }
            }
            ans++;
        }
        return fresh > 0 ? -1 : ans;
    }
}
