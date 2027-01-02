class Solution {
    public int integerReplacement(int n) {
        int sum = 0;
        return recursion((long) n, sum);
    }

    private int recursion(long n , int sum){
        if(n == 1){
            return sum;
        }

        if(n%2==0){
            return recursion(n/2, sum+1);
        }
        int dec = recursion(n-1, sum+1);
        int inc = recursion(n+1, sum+1);

        return Math.min(dec, inc);

    }
}