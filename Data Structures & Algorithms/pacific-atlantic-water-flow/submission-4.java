class Solution {
    boolean pecific, atlantic;
    List<List<Integer>> ans = new ArrayList<>();
    int[] dirx = {0, 0, 1, -1};
    int[] diry = {1, -1, 0, 0};
    public List<List<Integer>> pacificAtlantic(int[][] h) {
        int rows = h.length;
        int cols = h[0].length;
        /*int prevMax = Integer.MAX_VALUE;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                pecific = false;
                atlantic = false;
                dfs(h, i, j, prevMax);
                if (pecific && atlantic) {
                    ans.add(List.of(i, j));
                }
            }
        }*/

        boolean[][] pec = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];

        Deque<int[]> pecQ = new ArrayDeque<>();
        Deque<int[]> atlQ = new ArrayDeque<>();

        //fill the queue with initial side indexs as they can reach atleast one sea from the border
        for(int j=0; j<cols; j++) {
            pecQ.offer(new int[]{0, j});
            atlQ.offer(new int[]{rows - 1, j});
        }

        for(int i=0; i<rows; i++) {
            pecQ.offer(new int[]{i ,0});
            atlQ.offer(new int[]{i ,cols-1});
        }

        bfs(pecQ, pec, h);
        bfs(atlQ, atl, h);
        
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(pec[i][j] && atl[i][j]) {
                    ans.add(List.of(i, j));
                }
            }
        }
        return ans;
    }

    private void bfs(Deque<int[]> q, boolean[][] sea, int[][] h) {
        while(!q.isEmpty()) {
            int[] polled = q.poll();
            int x = polled[0], y = polled[1];
            sea[x][y] = true;
            for(int i=0; i<4; i++) {
                int nx = x + dirx[i];
                int ny = y + diry[i];

                if(nx >= 0 && ny >=0 && nx <h.length && ny <h[0].length && !sea[nx][ny] && h[nx][ny] >= h[x][y]) {
                    sea[nx][ny] = true;
                    q.offer(new int[]{nx, ny});
                }
            }
        }
    }

    // private void dfs(int[][] h, int i, int j, int prevMax) {
    //     int rows = h.length;
    //     int cols = h[0].length;
    //     if (i < 0 || j < 0) {
    //         pecific = true;
    //         return;
    //     }

    //     if (i >= rows || j >= cols) {
    //         atlantic = true;
    //         return;
    //     }
    //     int curr = h[i][j];
    //     // flow of water can't happen
    //     if (curr > prevMax) {
    //         return;
    //     }

    //     h[i][j] = Integer.MAX_VALUE;
    //     for (int k = 0; k < 4; k++) {
    //         dfs(h, i + dirx[k], j + diry[k], curr);
    //         if (pecific && atlantic) {
    //             break;
    //         }
    //     }
    //     h[i][j] = curr;
    // }
}
