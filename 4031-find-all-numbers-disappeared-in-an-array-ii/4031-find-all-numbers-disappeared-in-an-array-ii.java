class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {

        List<List<Integer>> list = new ArrayList<>();

        List<Integer> bound = new ArrayList<>();

        int idx = 0;

        int count = lower;

        Arrays.sort(nums);

        int n = nums.length;

        if (lower > nums[n - 1]) {
            bound.add(lower);
            bound.add(upper);
            list.add(bound);

            return list;
        }

        while (idx < nums.length) {

            int start = count;
            if(nums[idx] < count){
                idx++;
                continue;
            }
            while (nums[idx] != count) {
                count++;
                if (count > upper) {
                    int end = upper;
                    if(start <= end){
                        bound.add(start);
                        bound.add(end);
                        list.add(bound);
                    }
                    return list;
                }
            }
            int end = count - 1;
            if (start <= end) {
                bound.add(start);
                bound.add(end);
                list.add(bound);
                bound = new ArrayList<>();
            }
            idx++;
            count++;
        }

        if (count <= upper) {
            int start = count;
            int end = upper;
            bound.add(start);
            bound.add(end);
            list.add(bound);
        }

        return list;
    }
}