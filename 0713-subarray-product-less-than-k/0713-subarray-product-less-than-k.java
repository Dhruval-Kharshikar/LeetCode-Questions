class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1 ) return 0;


        int product = 1;
        int start = 0;
        int length = 0;

        for(int i=0; i<nums.length; i++){

            product *= nums[i];


            while(product >= k){
                product /= nums[start];
                start++;
            }

            length += i - start + 1;
        }


        return length;
    }
}