class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int lb = lowerBound(nums, target, n);
        int ub = upperBound(nums, target, n);


        if (lb == n || nums[lb] != target) {
            return new int[]{-1, -1};
        }

        return new int[]{lb, ub-1};

    }

    public int lowerBound(int[] nums, int target, int n){
        int low = 0;
        int high = n;

        while(low < high){
            int mid = (low + high)/2;

            if(nums[mid] >= target){
                high = mid;
            }else{
                low = mid + 1;
            }

        }

        return low;
    }

    public int upperBound(int [] nums, int target, int n ){
        int low = 0;
        int high = n;

        while(low < high){
            int mid = (low + high)/2;

            if(nums[mid] > target){
                high = mid;
            }else{
                low = mid + 1;
            }

        }

        return low;
    }
}