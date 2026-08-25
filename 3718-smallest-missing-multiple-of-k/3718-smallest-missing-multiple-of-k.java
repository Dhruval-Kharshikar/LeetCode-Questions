class Solution {
    public int missingMultiple(int[] nums, int k) {

        int[] freq = new int[101];
        int count = 1;

        for(int ele : nums){
            freq[ele]++;
        }

        while(true){
            int product = k*count;
            if(product > 100 || freq[product] == 0){
                return product;
            }
            count++;
        }
    }
}