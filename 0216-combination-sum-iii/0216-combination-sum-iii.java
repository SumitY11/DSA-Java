class Solution {
    private void track(int start, int k, int target, List<Integer> curr, List<List<Integer>> ans){
        if(curr.size()==k){
            if(target == 0){
                ans.add(new ArrayList<>(curr));
            }
            return;
        }

        for(int num = start; num<=9; num++){
            if(num > target){
                break;
            }

            curr.add(num);
            track(num+1, k, target-num, curr, ans);
            curr.remove(curr.size()-1);
        }
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        track(1,k,n,curr, ans);
        return ans;
    }
}