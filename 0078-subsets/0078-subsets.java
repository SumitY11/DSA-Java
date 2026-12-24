class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int mask = 1<<n;

        // Power Set using binary Mask
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i<mask; i++){
            List<Integer> curr = new ArrayList<>();

            for(int j = 0; j<n; j++){
                if((i & (1 << j)) != 0){
                    curr.add(nums[j]);
                }
            }
            ans.add(curr);
        }

        return ans;
    }
}