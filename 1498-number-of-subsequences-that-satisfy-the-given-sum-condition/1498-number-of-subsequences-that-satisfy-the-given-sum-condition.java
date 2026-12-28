class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);

        int left = 0;
        int right = nums.length-1;
        long count = 0;

        int MOD = 1_000_000_007;
        int[] pow = new int[nums.length];

        pow[0] = 1;
        for(int i = 1; i<nums.length; i++){
            pow[i] = (int)((long)pow[i-1]*2 % MOD);
        }

        while(left<=right){
            if(nums[left] + nums[right] <= target){
                count = (count + pow[right-left]) % MOD;
                left++;
            }else{
                right--;
            }
        }

        return (int)count;
    }
}