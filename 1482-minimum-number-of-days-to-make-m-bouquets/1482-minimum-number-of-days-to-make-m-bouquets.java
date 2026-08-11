class Solution {

    public boolean isPossible(int[] arr, int mid, int m, int k){
        int curr = 0;
        int count = 0;

        for(int ele : arr){
            if(ele <=mid){
                count++;
            }
            else{
                count = 0;
            }
            if(count == k){
                count = 0;
                curr += 1;
            }
        }
        return curr >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int left = 0;
        int right = 0;
        int len = bloomDay.length;
        int ans = -1;

        for(int i : bloomDay){
            left = Math.min(i, left);
            right = Math.max(i, right);
        }

        while(left <= right){
            int mid = left + (right - left)/2;

            if(isPossible(bloomDay, mid, m ,k)){
                ans = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }

        return ans;
    }
}