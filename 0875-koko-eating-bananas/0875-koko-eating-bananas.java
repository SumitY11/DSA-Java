class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = piles[0];

        for(int i = 0; i<piles.length; i++){
            high = Math.max(high, piles[i]);
        }

        while(low <= high){
            int mid = low + (high - low)/2;

            if(totalHours(piles, mid) <= h){
                high = mid -1;
            }else{
                low = mid+1;
            }
        }

        return low;
    }

    public long totalHours(int[] nums, int divisor ){
        long sum = 0;
        
        for(int i = 0; i<nums.length; i++){
            sum += (nums[i] + (long)divisor - 1)/divisor;
        }

        return sum;
    }
}