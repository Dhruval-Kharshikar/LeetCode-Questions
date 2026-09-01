class Solution {
    public int findPairs(int[] nums, int k) {

        if( nums == null || nums.length == 0 || k < 0) return 0;
        int count = 0;

        Map<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for(int i = 0 ; i < n ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if( k == 0){
                if(entry.getValue() >= 2){
                    count++;
                }
            }
            else{
                if(map.containsKey(entry.getKey() + k)){
                    count++;
                }
            }
        }
        return count;
    }
}