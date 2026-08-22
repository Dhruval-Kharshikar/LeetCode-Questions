class Solution {
    public int[][] generateMatrix(int n) {
        int direction = 1;
        int total = n*n;
        int[][] mat = new int[n][n];
        int i=0; 
        int j=0;
        int count = 1;
        int firstrow = 0;
        int lastrow = n-1; 


        while( count <= total ){

            if(direction == 1){
                mat[i][j] = count;
                System.out.println(mat[i][j]);
                if(j == lastrow){
                    direction = 2;
                    i++;
                }
                else{
                    j++;
                }
            }
            else if(direction == 2){
                mat[i][j] = count;
                System.out.println(mat[i][j]);
                if(i == lastrow){
                    direction = 3;
                    j--;
                }
                else{
                    i++;
                }
            }
            else if(direction == 3){
                mat[i][j] = count;
                System.out.println(mat[i][j]);
                if(j == firstrow){
                    direction = 4;
                    i--;
                }
                else{
                    j--;
                }
            }
            else if(direction == 4){
                mat[i][j] = count;
                System.out.println(mat[i][j]);
                if(i == firstrow+1){
                    direction = 1;
                    firstrow++;
                    lastrow--;
                    j++;
                }
                else{
                    i--;
                }
            }

            count++;
        }

        return mat;
    }
}