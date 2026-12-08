class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 1;
        Set<Integer>st = new HashSet<>();
        int n = nums.length;

        if (nums.length == 0) {
            return 0;
        }

        for(int i =0; i<n; i++){
            st.add(nums[i]);
        }

        for(int it: st){
            if(!st.contains(it-1)){
                int count = 1;
                int x = it;

                while(st.contains(x+1)){
                    x++;
                    count++;
                }
                longest = Math.max(longest, count);    
            }
        }
     return longest;
    }
}