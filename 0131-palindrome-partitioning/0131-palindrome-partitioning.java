class Solution {
    private boolean palindrom(String s, int left, int right){
        while(left<right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private void backtrack(int start, String s, List<String> curr, List<List<String>> ans){
        if(start == s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int last = start; last<s.length(); last++){
            if(palindrom(s, start, last)){
                curr.add(s.substring(start, last+1));
                backtrack(last+1, s, curr, ans);
                curr.remove(curr.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();

        backtrack(0,s,curr, ans);
        return ans;
    }
}