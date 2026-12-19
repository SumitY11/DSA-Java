class Solution {
    public String removeOuterParentheses(String s) {
       int depth = 0;
       String result = "";

       for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                if(depth > 0){
                    result += s.charAt(i);
                }        
                    depth++;
            } else{
                depth --;
                if(depth > 0){
                    result += s.charAt(i);
                }

            }
            
        } 

       return result;
    }
}