class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = nums[0];

        for (int i = 1; i < nums.length; i++) {
            high = Math.max(high, nums[i]);
        }

        while(low<=high){
            int mid = (low+high)/2;

            if(sumOfDiv(nums, mid) <= threshold){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }

        return low;


    }

    public int sumOfDiv(int[] nums, int divisor){
        int sum = 0;

        for(int i = 0; i<nums.length; i++){
            sum += (nums[i] + divisor - 1)/divisor;
        }
        return sum;
    }
}