class Solution {
    List<List<String>> ans = new ArrayList<>();
    Set<Integer> col = new HashSet<>();
    Set<Integer> positiveDia = new HashSet<>();
    Set<Integer> negativeDia = new HashSet<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++) {
            for(int j=0; j<n; j++) {
                board[i][j]='.';
            }
        }
        int row = 0;
        backtrack(row, n, board);
        return ans;
    }

    private void backtrack(int curRow, int n, char[][] board) {
        if(curRow == n) {
            List<String> copy = new ArrayList<>();
            for(char[] row : board) {
                copy.add(new String(row));
            }
            ans.add(copy);
            return;
        }

        for(int c=0; c<n; c++) {
            if(col.contains(c) || positiveDia.contains(c + curRow) || negativeDia.contains(c - curRow)) {
                continue;
            }

            col.add(c);
            positiveDia.add(c+curRow);
            negativeDia.add(c-curRow);
            board[curRow][c] = 'Q';
            backtrack(curRow+1, n, board);
            col.remove(c);
            positiveDia.remove(c+curRow);
            negativeDia.remove(c-curRow);
            board[curRow][c] = '.';
        }
    }
}
