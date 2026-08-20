class Solution {
    public int addDigits(int num) {
        while(num/10 != 0){
            int digit = num;
            int sum = 0;
            while(digit*10 != 0){
                int dig = digit%10;
                sum += dig;
                digit/=10;
            }
            num = sum;
        }
        return num;
    }
}