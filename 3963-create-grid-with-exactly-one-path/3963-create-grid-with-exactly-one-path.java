class Solution {
    public String[] createGrid(int m, int n) {

        String[] answer = new String[m];

        for(int i = 0; i<m; i++){

            String temp = "";
            for(int j=0; j<n; j++){

                if( i == 0 || j == n - 1){
                    temp += ".";
                }
                else{
                    temp += "#";
                }
            }
            answer[i] = temp;
        }
        return answer;
    }
}