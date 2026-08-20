class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        
        List<Integer> list = new ArrayList<>();
        int direction = 1;
        int i = 0;
        int j = 0;
        int n = mat.length;
        int m = mat[0].length;
        int firstrow = 0;
        int lastrow = n-1;
        int firstcol = 0;
        int lastcol = m-1;

        int total = m*n;

        while(list.size() < total){
            if(direction == 1){
                if(j == lastcol){
                    direction = 2;
                    list.add(mat[i][j]);
                    i++;
                }else{
                    list.add(mat[i][j]);
                    j++;
                }
            }
            else if(direction == 2){
                if(i == lastrow){
                    direction = 3;
                    list.add(mat[i][j]);
                    j--;
                }else{
                    list.add(mat[i][j]);
                    i++;
                }
            }
            else if(direction == 3){
                if(j == firstcol){
                    direction = 4;
                    list.add(mat[i][j]);
                    i--;
                }else{
                    list.add(mat[i][j]);
                    j--;
                }
            }
            else if(direction == 4){
                if(i == firstrow){
                    i++;
                    direction = 1;
                    firstrow += 1;
                    firstcol += 1;
                    lastrow -= 1;
                    lastcol -= 1;
                    j++;
                }else{
                    list.add(mat[i][j]);
                    i--;
                }
            }
        }
        return list;
    }
}