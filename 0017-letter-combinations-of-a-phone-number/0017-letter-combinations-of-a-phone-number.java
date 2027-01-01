class Solution {
    private void backtrack(int index, String digits, String[] map, StringBuilder curr, List<String> ans){
        if(index == digits.length()){
            ans.add(curr.toString());
            return;
        }

        String letters = map[digits.charAt(index) - '0'];

        for(char letter : letters.toCharArray()){
            curr.append(letter);
            backtrack(index+1, digits, map, curr, ans);
            curr.deleteCharAt(curr.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        
        if (digits == null || digits.length() == 0) {
            return ans;
        }

        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };
        StringBuilder curr = new StringBuilder();
        backtrack(0, digits, map, curr, ans);
        return ans;   
    }
}