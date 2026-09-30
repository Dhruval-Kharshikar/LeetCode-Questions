class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int maxlength = Integer.MAX_VALUE;

        int sum = 0;
        int left = 0;

        for(int i=0; i<nums.length; i++){
            sum += nums[i];

            if( sum >= target){
                while(sum >= target){
                    maxlength = Math.min(maxlength, i - left + 1);
                    sum -= nums[left];
                    left++;
                }
            }
        }

        if( maxlength > nums.length){
            maxlength = 0;
        }
        

        return maxlength;
    }
}