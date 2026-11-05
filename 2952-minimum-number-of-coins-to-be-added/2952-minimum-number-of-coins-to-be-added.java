class Solution {
    public int minimumAddedCoins(int[] coins, int target) {
        
        Arrays.sort(coins);
        long maxreach = 0;
        int addedcoins = 0;

        for(int coin : coins){
            while(coin > maxreach + 1){
                maxreach += maxreach + 1;
                addedcoins++;
            }
            maxreach += coin;
        }

        while(maxreach < target){
            maxreach += maxreach + 1;
            addedcoins++;
        }
        return addedcoins;
    }
}