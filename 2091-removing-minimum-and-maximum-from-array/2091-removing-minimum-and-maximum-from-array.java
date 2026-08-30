class Solution {
    public int minimumDeletions(int[] nums) {
        if(nums.length == 1) return 1;

        int max = 0;
        int min = 0;
        int n = nums.length;

        for(int i=0; i<n; i++){
            if(nums[i] > nums[max]) max = i;
            if(nums[i] < nums[min]) min = i;
        }

        int a = max;
        int b = min;

        if(a > b){
            int temp = a;
            a = b;
            b = temp;
        }

        int dist = Math.abs(a - b);
        int ans = 0;

        ans = Math.min((a+1 + (n - b)), Math.min((n - b + dist),(a + 1 + dist)));

        return ans;
    }
}