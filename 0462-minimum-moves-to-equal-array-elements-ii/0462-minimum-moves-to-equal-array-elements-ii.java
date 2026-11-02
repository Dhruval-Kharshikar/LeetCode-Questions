class Solution {
    public int minMoves2(int[] nums) {
        
        Arrays.sort(nums);

        int count = 0;
        int n = nums.length;
        long median = nums[n/2];

        for(long num : nums){
            count += Math.abs(num - median);
        }

        return count;
    }
}