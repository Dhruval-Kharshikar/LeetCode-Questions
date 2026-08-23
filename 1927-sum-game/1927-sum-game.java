class Solution {
    public boolean sumGame(String nums) {

        int leftsum = 0;
        int rightsum = 0;
        int leftq = 0;
        int rightq = 0;

        int n = nums.length();

        for(int i = 0 ; i < n/2 ; i++){
            if(nums.charAt(i) == '?') leftq++;
            else{
                leftsum += nums.charAt(i) - '0';
            }
        }

        for(int i = n/2 ; i < n ; i++){
            if(nums.charAt(i) == '?') rightq++;
            else{
                rightsum += nums.charAt(i) - '0';
            }
        }

        return (leftsum - rightsum)*2 != (rightq - leftq)*9;
    }
}