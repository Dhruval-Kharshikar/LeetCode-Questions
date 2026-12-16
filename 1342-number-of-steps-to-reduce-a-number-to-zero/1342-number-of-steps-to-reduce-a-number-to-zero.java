class Solution {
    public int numberOfSteps(int num) {
        int count = 0;

        return recursion(count, num);
    }
    public static int recursion(int count, int num){
        if(num == 0) return count;
        else if(num%2==0) {
            num /= 2;
            return recursion(count+1, num);
        }
        else{
            num -= 1;
            return recursion(count+1, num);
        }
    }
}