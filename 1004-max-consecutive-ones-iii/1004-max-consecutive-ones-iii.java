class Solution {
    public int longestOnes(int[] nums, int k) {

        int count = 0;
        int sum = 0;
        int start = 0;

        for(int end=0; end<nums.length; end++){

            if(nums[end] == 0){
                count++;
                while(start <= end && count > k){
                    if(nums[start++] == 0) count--;
                }
            }
            sum = Math.max(sum, end - start + 1);
        }

        return sum;

    }
}