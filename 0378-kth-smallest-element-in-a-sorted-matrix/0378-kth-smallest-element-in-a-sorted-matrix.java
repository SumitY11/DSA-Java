class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int low = matrix[0][0];
        int high = matrix[rows-1][cols-1];

        while(low <= high){
            int mid = (low+high)/2;
            int count = countLessEqual(matrix, mid);

            if(count < k){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }

        return low;

    }
    private int countLessEqual(int[][] matrix, int mid) {
    int rows = matrix.length;
    int cols = matrix[0].length;

    int row = 0;
    int col = cols - 1;
    int count = 0;
    while(row < rows && col >= 0) {

        if(matrix[row][col] <= mid) {
            count += col + 1;
            row++;
        } else {
            col--;
        }
    }

    return count;
}
}