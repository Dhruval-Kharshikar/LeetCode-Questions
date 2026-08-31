class Solution {
    public int removeElement(int[] nums, int val) {

        int n = nums.length;
        int left = 0;
        int right = n - 1;
        int count = 0;

        while(left <= right){
            if(nums[left] == val){
                if(nums[right] == val){
                    right--;
                }
                else{
                    int temp = nums[left];
                    nums[left] = nums[right];
                    nums[right] = temp;
                    count++;
                    left++;
                    right--;
                }
            }
            else if(nums[left] != val){
                left++;
                count++;
            }
            else if(nums[right] == val){
                right--;
            }
        }

        return count;
    }
}