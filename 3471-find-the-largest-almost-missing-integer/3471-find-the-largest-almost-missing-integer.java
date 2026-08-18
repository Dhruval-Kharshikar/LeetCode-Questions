class Solution {
    public int largestInteger(int[] nums, int k) {


        if(k == nums.length){
            int ans = 0;
            for(int i : nums){
                ans = Math.max(i, ans);
            }
            return ans;
        }

        if(k == 1){
            int[] arr = new int[51];
            for(int i : nums){
                arr[i]++;
            }
            int count = -1;
            for(int i : nums){
                if(arr[i] == 1){
                    count = Math.max(count,i);
                }
            }

            return count;
        }
        else{

            HashMap<Integer, Integer> map = new HashMap<>();

            int left = 0;
            int right = k-1;

            while(right < nums.length){
                int[] arr = new int[51];
                for(int i=left; i<=right; i++){
                    if(arr[nums[i]] != 1){
                        arr[nums[i]]++;
                        map.put(nums[i] , map.getOrDefault(nums[i], 0) + 1);
                    }
                }
                left++;
                right++;
            }
            int ans = -1;
            for(int num : nums){
                if(map.get(num) == 1){
                    ans = Math.max(num, ans);
                }
            }
            return ans;
        }

    }
}