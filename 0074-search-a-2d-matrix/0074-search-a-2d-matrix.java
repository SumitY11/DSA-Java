class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        if(n == 0 || m == 0){
            return false;
        }

        int low = 0;
        int high = n*m-1;

        while(low<=high){
            int mid = (low+high)/2;
            int row = mid/m;
            int cols = mid % m;

            if(matrix[row][cols] == target) return true;

            if(matrix[row][cols] < target){
                low = mid+1;
            }else{
                high = mid - 1;
            }
        }

        return false;
    }
}