class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();

        recursion(nums, 0, list);
        
        return list;
    }

    private void recursion(int[] nums, int idx, List<List<Integer>> list){
        
        if(idx >= nums.length){

            List<Integer> temp = new ArrayList<>();
            for(int num : nums) temp.add(num);
            list.add(temp);
        
            return;
        }

        for(int idy=idx; idy<nums.length; idy++){

            swap(idx, idy, nums);
            recursion(nums, idx+1, list);
            swap(idx, idy, nums);
        }
    }
    
    private void swap(int a, int b, int[] nums){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}