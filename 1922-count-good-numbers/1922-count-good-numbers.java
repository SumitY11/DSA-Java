class Solution {

    private static final long MOD = 1000000007;

    private boolean valid(int index, int digit){
        if(index % 2 == 0){
            return digit == 0 || digit == 2 || digit == 4 || digit == 6 || digit == 8;
        }

        return digit == 2 || digit == 3 || digit == 5 || digit == 7;
    }

    public int countGoodNumbers(long n) {
        long even = (n+1)/2;
        long odd = n/2;

        return (int) ((power(5, even) * power(4, odd)) % MOD);
    }

    private long power(long base, long exp){
        long result = 1;
        while(exp > 0){
            if(exp % 2 == 1){
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp /= 2;
        }

        return result;
    }
}