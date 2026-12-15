class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 1;
        int high = arr.length + k;

        while(low<= high){
            int mid = (low + high)/2;

            if(missing(arr, mid) < k){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
           
        }

        return low;
    }

    public int missing(int[] arr, int mid){
        int count = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] <= mid){
                count++;
            }
        }

        return mid - count;
    }
}