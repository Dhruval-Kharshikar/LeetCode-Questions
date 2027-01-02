class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        
        return recursion(nums, target, 0, 0);
    }

    private int recursion(int[] nums, int target, int idx, int sum){
        if(idx == nums.length){
            if(sum == target){
                return 1;
            }
            return 0;
        }
        int count = 0;
        count += recursion(nums, target, idx + 1, sum + nums[idx]);
        count += recursion(nums, target, idx + 1, sum - nums[idx]);

        return count;

    }
}