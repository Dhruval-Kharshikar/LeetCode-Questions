class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int len = weights.length;
        int left = 0;
        int right = 0;
        int ans = 0;

        for(int ele : weights){
            left = Math.max(left, ele);
            right += ele;
        }

        while(left <= right){
            int mid = left + (right - left)/2;

            if(isPossible(weights, mid, days)){
                
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        return left;
    }

    boolean isPossible(int[] arr, int mid, int days){
        int count  = 1;
        int sum = 0;

        for(int ele : arr){
            if(ele + sum > mid){
                count++;
                sum = ele;
            }else{
                sum += ele;
            }
        }
        return count<=days;
    }
}