class Solution {
    public int myAtoi(String s) {
        int result = 0;
        int pos = 1;
        int i = 0;

        while(i < s.length() && s.charAt(i) == ' '){
            i++;
        }

        if(i<s.length() && s.charAt(i) == '-'){
            pos = -1;
            i++;
        }else if(i<s.length() && s.charAt(i) == '+'){
            i++;
        }

        while(i<s.length()){
            char ch = s.charAt(i);
            if(ch < '0' || ch > '9'){
                break;
            }
            
            int digit = ch - '0';

            if(result > Integer.MAX_VALUE/10 || result == Integer.MAX_VALUE/10 && digit > 7){
                return pos == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result*10+digit;
            i++;
        }

        return pos*result;
    }
}