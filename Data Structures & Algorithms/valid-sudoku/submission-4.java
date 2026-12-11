class Solution {
    public boolean isValidSudoku(char[][] board) {
        //rows check
        for(int i=0; i<9; i++) {
            Set<Character> row = new HashSet<Character>();
            for(int j=0; j<9; j++) {
                if(board[i][j] == '.') continue;
                if(row.contains(board[i][j])) {
                    return false;
                }
                row.add(board[i][j]);
            }
        }

        //cols check
        for(int j=0; j<9; j++) {
            Set<Character> col = new HashSet<Character>();
            for(int i=0; i<9; i++) {
                if(board[i][j] == '.') continue;
                if(col.contains(board[i][j])) {
                    return false;
                }
                col.add(board[i][j]);
            }
        }

        //square check
        for(int sq=0; sq<9; sq++) {
            Set<Character> s = new HashSet<Character>();
            for(int i=0; i<3; i++) {
                for(int j=0; j<3; j++) {
                    int row = (sq/3) * 3 + i;
                    int col = (sq%3) * 3 + j;

                    if(board[row][col] == '.') continue;

                    if(s.contains(board[row][col])) {
                        return false;
                    }

                    s.add(board[row][col]);
                }
            }
        }
        return true;
    }
}
