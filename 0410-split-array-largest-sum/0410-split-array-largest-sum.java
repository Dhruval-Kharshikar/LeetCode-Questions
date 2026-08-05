class Solution {
    public int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int ans = 0;

        for(int i=0; i<nums.length; i++){
            left = Math.max(left, nums[i]);
            right += nums[i];
        }

        while(left <= right){
            int mid = left + (right - left)/2;

            if(isPossible(nums, k, mid)){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }

        return ans;
    }

    public boolean isPossible(int nums[], int k, int mid){
        int split = 1;
        int sum = 0;

        for(int num : nums){
            if(num > mid)return false;
            if(sum + num > mid){
                split++;
                sum = num;
                if(split > k) return false;
            }
            else{
                sum += num;
            }
        }
        return true;
    }
}