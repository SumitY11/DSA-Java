class Solution {
    public int numberOfSubstrings(String s) {
        int left = 0;
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int subArray = 0;

        for(int right = 0; right<s.length(); right++){
            if(s.charAt(right) == 'a') countA++;
            else if (s.charAt(right) == 'b') countB++;
            else if (s.charAt(right) == 'c') countC++;

            while(countA > 0 && countB > 0 && countC > 0){
                subArray += s.length() - right;

                if(s.charAt(left) == 'a') countA--;
                else if(s.charAt(left) == 'b') countB--;
                else if(s.charAt(left) == 'c') countC--;

                left++; 
            }
        }
    return subArray;
    }
}