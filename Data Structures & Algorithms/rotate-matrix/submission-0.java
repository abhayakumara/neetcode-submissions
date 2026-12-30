class Solution {
    public void rotate(int[][] mat) {
        //swap all the rows
        int n = mat.length;

        int s = 0, e = n-1;

        while(s < e) {
            int[] temp = mat[s];
            mat[s] = mat[e];
            mat[e] = temp;
            s++;e--;
        }
        
        // now you transpose => cols will become rows and rows will become columns
        for(int i=0; i<n; i++) {
            for(int j=i+1; j<n; j++) {
                int temp = mat[j][i];
                mat[j][i] = mat[i][j];
                mat[i][j] = temp;
            }
        }
    }
}
