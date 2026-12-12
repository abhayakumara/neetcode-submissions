class Solution {
    public boolean searchMatrix(int[][] mat, int t) {
        int m = mat.length, n = mat[0].length;

        int s = 0, e = m * n -1;

        while(s <= e) {
            int mid = s + (e - s)/2;

            int row = mid/n;
            int col = mid % n;

            if(mat[row][col] == t) {
                return true;
            } else if(mat[row][col] > t) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return false;
    }
}
