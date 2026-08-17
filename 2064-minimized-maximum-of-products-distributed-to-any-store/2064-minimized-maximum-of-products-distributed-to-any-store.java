class Solution {
    public int minimizedMaximum(int n, int[] quantities) {
        int left = 1;
        int right = 0;

        for(int i : quantities){
            right = Math.max(right, i);
        }

        int ans = Integer.MAX_VALUE;

        while(left <= right){
            int mid = left + (right - left)/2;

            if(possible(quantities, mid, n)){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        return ans;
    }

    public boolean possible(int[] nums, int mid, int n){
        int count = 0;
        // int last = nums[0];

        for(int ele : nums){
            count += Math.ceil((double) ele/mid);
        }
        return count <= n;
    }
}