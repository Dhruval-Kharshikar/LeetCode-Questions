class Solution {
    public int[] searchRange(int[] nums, int target) {
        

        int left = 0;
        int right = nums.length - 1;
        int[] arr = {-1,-1};

        while(left <= right){
            int mid = left + (right-left)/2;
            
            if(nums[mid] >= target) {
                if(nums[mid] == target ){
                    arr[0] = mid;
                }
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
            
        
        }

        if(arr[0] == -1) return arr;

        left = 0;
        right = nums.length - 1;

        while(left <= right){
            int mid = left + (right-left)/2;
            
            if(nums[mid] <= target) {
                if(nums[mid] == target ){
                    arr[1] = mid;
                }
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        
        }

        return arr;
    }
}