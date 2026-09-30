class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int maxlength = Integer.MAX_VALUE;

        int i = -1;
        int sum = 0;
        int left = 0;
        int right = -1; 

        while(i < nums.length){


            if( sum >= target){
                maxlength = Math.min(maxlength, right - left + 1);
                sum -= nums[left];
                left++;
            }
            else{
                right++;
                i++;
                if( i >= nums.length){
                    break;
                }
                sum += nums[i];
            }
            
        }

        if( maxlength > nums.length){
            maxlength = 0;
        }
        

        return maxlength;
    }
}