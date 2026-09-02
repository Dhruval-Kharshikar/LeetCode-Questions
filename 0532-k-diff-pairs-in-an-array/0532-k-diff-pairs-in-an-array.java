class Solution {
    public int findPairs(int[] nums, int k) {
        
        int n = nums.length;
        int count  = 0;

        Arrays.sort(nums);

        for(int i=0; i < n - 1; i++){
            if( i  > 0 && nums[i] == nums[ i - 1]) continue;
            int left = i + 1;
            int right = n - 1;
            while(left <= right){
                int mid = left + (right  - left)/2;

                int diff = nums[i] + k;

                if( diff > nums[mid]){
                    left = mid + 1;
                }
                else if(diff < nums[mid]){
                    right = mid - 1;
                }
                else{
                    count++;
                    break;
                }

            }

        }
        return count;

    }
}