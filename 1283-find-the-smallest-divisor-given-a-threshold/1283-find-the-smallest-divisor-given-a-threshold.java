class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 0;
        int right = 0;

        for(int ele : nums){
            right = Math.max(right, ele);
            left = Math.min(left, ele);
        }
        int ans = right;

        while(left <= right){
            int mid = left + (right - left)/2;

            if(possible(nums, mid, threshold)){
                ans = mid;
                right = mid - 1;

            }else{
                left = mid + 1;
            }
        }
        return ans;
    }

    public boolean possible(int[] nums, int mid, int threshold){
        long sum = 0 ;
        for(int ele : nums){
            sum += Math.ceil((double) ele/mid);
            if(sum > threshold) return false;
        }

        return true;
    }
}