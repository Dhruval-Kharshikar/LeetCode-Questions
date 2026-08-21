class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int total = 0;
        int count = 0;
        for(int ele : nums){
            if(ele == 1){
                count += 1;
            }
            else{
                total = Math.max(count, total);
                count = 0;
            }
        }
        total = Math.max(count, total);


        return total;
    }
}