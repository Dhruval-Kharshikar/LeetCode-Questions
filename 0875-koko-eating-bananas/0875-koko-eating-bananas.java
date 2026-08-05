class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int max = 0;
        for(int i=0; i<piles.length; i++){
            max = Math.max(max, piles[i]);
        }
        int left = 1;
        int right = max;
        int ans = 0;

        while(left <= right){
            int mid = left + (right - left)/2;

            // int total_hours = 0;
            long sum = 0;
            for(int i=0; i<piles.length; i++){
                sum += piles[i]/mid;
                sum += ((piles[i]%mid) != 0)?1:0;
            }

            if(sum > h) left = mid + 1;
            else if(sum<= h) 
            {
                ans = mid;
                right = mid - 1;
            }
            
        }

        return ans;
    }
}