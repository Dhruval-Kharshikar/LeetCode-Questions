class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int trg) {

        List<List<Integer>> list = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        recursion(arr, trg, list, temp, 0, 0);

        return list;
    }

    public static void recursion(int[] arr, 
            int trg, 
            List<List<Integer>> list, 
            List<Integer> temp, 
            int sum,
            int idx)
    {
        if(sum >= trg || idx >= arr.length){
            if(sum == trg){
                list.add(new ArrayList<>(temp));
                System.out.println(temp);
            }
            return;
        }
        sum += arr[idx];
        temp.add(arr[idx]);

        recursion(arr, trg, list, temp, sum, idx);

        sum -= temp.get(temp.size() - 1);
        temp.remove(temp.size() - 1);

        recursion(arr, trg, list, temp, sum, idx+=1);

        return;
    }
}