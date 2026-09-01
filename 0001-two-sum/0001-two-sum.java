class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> map = new HashMap<>();

        int idx = 0;

        for(int ele : nums){
            map.put(ele , idx++);
        }

        int n = nums.length;

        for(int i=0; i<n; i++){
            if(map.containsKey(target - nums[i]) && map.get(target - nums[i]) != i){
                return new int[]{i , map.get( target - nums[i])};
            }
        }
        return new int[]{ -1, -1};
    }
}