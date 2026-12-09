class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low = 0;
        int high = n-1;
        return binarySearch(nums, low, high, target);
    }

    public int binarySearch(int[] nums, int low, int high, int target)
    {

        while(low<= high){
            int mid = low + (high - low)/2;

            if(nums[mid] == target){
                return mid;
            }else if (target > nums[mid]){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }

        return -1;
    }
}