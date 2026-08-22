class Solution {
    public boolean checkDivisibility(int n) {

        if(n < 10) return false;
        int num = n;
        long sum = 0;
        long product = 1;
        while( n > 0){
            int digit = n%10;

            product *= digit;
            sum += digit;
            n/=10;
        }
        long total = product + sum;

        return (num%total)==0;

    }
}