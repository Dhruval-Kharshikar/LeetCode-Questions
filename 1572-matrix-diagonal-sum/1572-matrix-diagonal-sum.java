class Solution {
    public int diagonalSum(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;
        int sum = 0;

        if(n == 1) return mat[0][0];

        int i=0;
        int j=0;
        while(i<n){
            sum+= mat[i][j];
            i++;
            j++;
        }
        j = 0;
        i -=1;
        while(i>=0){
            sum+= mat[i][j];
            i--;
            j++;
        }

        if(n%2!=0) sum -= mat[n/2][n/2];
        return sum;
    }
}