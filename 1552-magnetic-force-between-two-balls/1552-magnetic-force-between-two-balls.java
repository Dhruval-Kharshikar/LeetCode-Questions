class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int left = 1;
        int right = position[n-1] - position[0];
        int ans = 0;


        while(left <= right){
            int mid = left + (right - left)/2;

            if(isPossible(position, mid, m)){
                ans = mid;
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return ans;
    }

    public boolean isPossible(int arr[], int mid, int m){
        int count = 1;
        int last = arr[0];

        for(int ele : arr){

            if( ele - last >= mid){

                last = ele;
                count++;
            }
        }
        return count>=m;
    }
}