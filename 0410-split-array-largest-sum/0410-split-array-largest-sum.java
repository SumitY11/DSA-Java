class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;

        for(int n : nums){
            low = Math.max(n, low);
            high += n;
        }

        while(low<=high){
            int mid = (low+high)/2;
            if(countSubArray(nums, mid) > k){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }

        return low;
    }

    public int countSubArray(int[] nums, int mid){
        int sum = 0;
        int count = 1;

        for(int i =0; i<nums.length; i++){
            if(sum + nums[i] > mid){
                count++;
                sum = nums[i];
            }else{
                sum += nums[i];
            }
        }
        return count;
    }
}