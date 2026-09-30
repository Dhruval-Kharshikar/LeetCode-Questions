class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        double maxavg = Integer.MIN_VALUE;

        int left = 0;
        int right = k - 1;
        int sum = 0;


        for(int i=0; i<nums.length; i++){

            sum += nums[i];

            if(i == right){
                double avg = (double) sum/k;
                maxavg = Math.max(avg, maxavg);
                right++;
                sum -= nums[left];
                left++;
            }
        }

        return maxavg;
    }
}