class Solution {
    public void setZeroes(int[][] m) {
        int rows = m.length, cols = m[0].length;

        boolean[] rowZ = new boolean[rows];
        boolean[] colZ = new boolean[cols];


        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(m[i][j] == 0) {
                    rowZ[i] = true;
                    colZ[j] = true;
                }
            }
        }

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(rowZ[i] || colZ[j]) {
                    m[i][j] = 0;
                }
            }
        }
    }
}
