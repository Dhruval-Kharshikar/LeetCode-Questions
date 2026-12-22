class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        
        int idx = 0;

        List<List<Integer>> list = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        recursion(nums, list, temp, idx);

        return list;
    }

    public static void recursion(int[] nums, 
                                List<List<Integer>> list,
                                List<Integer> temp,
                                int idx)
    {
        if(idx == nums.length){
            list.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[idx]);

        recursion(nums, list, temp, ++idx);

        temp.remove(temp.size() - 1);

        recursion(nums, list, temp, idx++);

        return;
    } 
}