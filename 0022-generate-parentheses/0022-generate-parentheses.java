class Solution {

    public void generate (int open, int close, int n, StringBuilder current, List<String> answer){
        if(current.length()==2*n){
            answer.add(current.toString());
            return;
        }

        if(open<n){
            current.append('(');
            generate(open+ 1, close,n,current, answer);
            current.deleteCharAt(current.length()-1);
        }

        if(close<open){
            current.append(')');
            generate(open, close+1,n,current, answer);
            current.deleteCharAt(current.length()-1);
        }
        
    }

    public List<String>generateParenthesis(int n ){
        List<String> answer = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        generate(0,0, n, current, answer);
        return answer;
    }
}