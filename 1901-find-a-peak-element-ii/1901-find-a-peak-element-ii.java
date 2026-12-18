class Solution {
    public int[] findPeakGrid(int[][] mat) {
       int rows = mat.length;
       int cols = mat[0].length;
       int high = rows-1;
       int low = 0;

        while(low<=high){
            int mid = low + (high - low)/2;
            int max = 0;
            for(int col = 1; col<cols; col++){
                if(mat[mid][col] > mat[mid][max]){
                    max = col;
                }
            }

            if((mid == 0 || mat[mid][max] > mat[mid-1][max]) &&
               (mid == rows-1 || mat[mid][max] > mat[mid+1][max])){
                return new int[]{mid,max};
            }else if(mid < rows-1 && mat[mid][max] < mat[mid+1][max]){
                low = mid +1;
            }else{
                high = mid -1;
            }
        }

        return new int[]{-1,-1};
    }
}