class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        recursion(candidates, target, 0, 0, list, temp);

        return new ArrayList<>(list);
    }

    public static void recursion(int[] candidates, 
        int target, 
        int idx, 
        int sum, 
        List<List<Integer>> list, 
        List<Integer> temp)
    {
        if(sum >= target){
            if(sum == target){
                list.add(new ArrayList<>(temp));
            }
            return;
        }

        for(int i=idx; i<candidates.length; i++){

            if(i > idx && candidates[i] == candidates[i - 1]) continue;

            if(candidates[i] > target) break;

            sum += candidates[i];
            temp.add(candidates[i]);

            recursion(candidates, target, i+1, sum, list, temp);

            sum -= candidates[i];
            temp.remove(temp.size() - 1);
        }

    }
}