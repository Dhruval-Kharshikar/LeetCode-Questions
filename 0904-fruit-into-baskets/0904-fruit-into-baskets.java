class Solution {
    public int totalFruit(int[] fruits) {
        
        int start = 0;
        int count = 0;
        int max = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for(int end=0; end < fruits.length; end++){

            map.put(fruits[end], map.getOrDefault(fruits[end], 0)+1);

            while(map.size() > 2){
                map.put(fruits[start], map.get(fruits[start])-1);

                if(map.get(fruits[start]) == 0){
                    map.remove(fruits[start]);
                }
                start++;
            }

            count = end - start + 1;
            max = Math.max(max,count);
        }
        return max;
    }
}