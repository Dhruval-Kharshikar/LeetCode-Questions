class Solution {
    public int smallestNumber(int n, int t) {
        int count = n;

        while(true){
            int digit = count;
            int product = 1;

            while(digit != 0){
                int dig = digit%10;
                product *= dig;
                digit /= 10;
            }

            if(product % t == 0) return count;
            count++;
        }
    }
}