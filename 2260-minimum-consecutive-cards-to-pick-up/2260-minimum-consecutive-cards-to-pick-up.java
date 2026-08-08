class Solution {
    public int minimumCardPickup(int[] cards) {
        Map<Integer, Integer> map = new HashMap<>();
        int count = Integer.MAX_VALUE;

        for(int i=0; i<cards.length; i++){
            if(!map.containsKey(cards[i])){
                map.put(cards[i] , i);
            }
            else{
                count = Math.min(count , i - map.get(cards[i]) + 1);
                map.put(cards[i] , i);
            }
        }

        return count==Integer.MAX_VALUE?-1:count;
    }
}