class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        if(rows == 0 || cols == 0) return false;

        int row = 0;
        int col = cols-1;

        while(row < rows && col >= 0){

            if(matrix[row][col] == target ) return true;

            if(matrix[row][col] > target){
                col--;
            }else{
                row++;
            }
        }

        return false;
    }
}