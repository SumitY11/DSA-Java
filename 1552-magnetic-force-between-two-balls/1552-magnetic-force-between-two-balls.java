class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int low = 1;
        int high = position[position.length - 1] - position[0];

        while(low<= high){
            int mid = (low+high)/2;
            if(canPlace(position, m, mid)){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        } 

        return high;
    }

    public boolean canPlace(int[] nums, int m, int distance ){
        int count = 1;
        int last = nums[0];

        for(int i = 1; i<nums.length; i++){
            if(nums[i] - last >= distance){
                count++;
                last = nums[i];

                    if(count == m){
                        return true;
                    }
            }
        }
        return false;
    }
}