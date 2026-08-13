class Solution {
    public int singleNonDuplicate(int[] nums) {
        int  left = 0;
        int right = nums.length - 1;

        if(nums.length < 2){
            return nums[0];
        }

        while(left <= right){
            int mid = left + (right - left)/2;

            if(mid == 0){
                if(nums[mid+1] == nums[mid]){
                    if((mid+1)%2==0) right = mid - 1;
                    else left = mid + 1;
                }
                else{
                    return nums[mid];
                }
            }else if(mid == nums.length - 1){
                if(nums[mid-1] == nums[mid]){
                    if(mid%2==0) right = mid - 1;
                    else left = mid  + 1;
                }
                else{
                    return nums[mid];
                }
            }
            else{
                if(nums[mid+1] == nums[mid]){
                    if((mid+1)%2==0) right = mid - 1;
                    else left = mid + 1;
                }
                else if(nums[mid-1] == nums[mid]){
                    if(mid%2==0) right = mid - 1;
                    else left = mid  + 1;
                }
                else{
                    return nums[mid];
                }
            }
        }
        return -1;
    }
}