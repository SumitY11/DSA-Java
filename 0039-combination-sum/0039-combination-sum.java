class Solution {
    private void track(int index, int target, int [] candidates, List<Integer> curr, List<List<Integer>> ans){

        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(index == candidates.length){
            return;
        }

        if(candidates[index] <= target){
            curr.add(candidates[index]);
            track(index, target - candidates[index], candidates, curr, ans);
            curr.remove(curr.size() -1 );
        }

        track(index + 1, target, candidates, curr, ans);
    }


    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        track(0, target, candidates, curr, ans);
        return ans;
    }
}