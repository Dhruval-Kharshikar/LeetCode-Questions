class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int max = 0;
        int min = Integer.MAX_VALUE;
        List<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
            max = Math.max(max, num);
            min = Math.min(min, num);
        }

        int idx = 0;

        for(int i=min; i <= max; i++){
            if( !set.contains(i) ){
                list.add(i);
            }
            else{
                idx++;
            }
        }
        return list;
    }
}