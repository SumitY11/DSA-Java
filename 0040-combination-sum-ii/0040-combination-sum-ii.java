class Solution {
    private void track(int start, int target, int[] candidates, List<Integer> curr, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int index = start; index<candidates.length; index++){
            if(index > start && candidates[index] == candidates[index -1]){
                continue;
            }

            if(candidates[index] > target){
                break;
            }

            curr.add(candidates[index]);
            track(index+1, target- candidates[index], candidates, curr, ans);
            curr.remove(curr.size()-1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        track(0,target, candidates, curr, ans);
        return ans;
    }
}