class Solution {
    public int maxWidthRamp(int[] nums) {
        
        int n = nums.length;
        Integer[] indices = new Integer[n];

        for(int i=0; i<n; i++){
            indices[i] = i;
        }

        Arrays.sort(indices , (a,b) -> Integer.compare(nums[a] , nums[b]) );

        int minIndex = n;
        int max = 0;

        for(int i : indices){
            max = Math.max(i - minIndex, max);

            minIndex = Math.min( i, minIndex);
        }
        

        return max;
    }
}