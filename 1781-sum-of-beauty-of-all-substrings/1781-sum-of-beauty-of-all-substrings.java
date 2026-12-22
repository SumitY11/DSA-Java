class Solution {
    public int beautySum(String s) {
        int n = s.length();
        int count = 0;

        for(int i = 0; i<n; i++){
            int[] freq = new int [26];

            for(int j = i; j<n; j++){
                freq[s.charAt(j) - 'a']++;
                int maxFreq = 0;
                int minFreq = j-i+1;

                for(int f: freq){
                    if(f>0){
                        maxFreq = Math.max(f, maxFreq);
                        minFreq = Math.min(f, minFreq);
                    }
                }

                count += maxFreq - minFreq;
            }
        }

        return count;

    }
}