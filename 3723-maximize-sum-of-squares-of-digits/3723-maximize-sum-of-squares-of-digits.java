class Solution {
    public String maxSumOfSquares(int num, int sum) {
         
        if(sum > 9*num) return "";

        StringBuilder answer = new StringBuilder();
        for(int i=0; i<num; i++){

            if( sum >= 9){
                answer.append(9);
            }
            else if(sum < 9){
                answer.append(sum);
            }
            sum -= 9;
            if(sum < 0){
                sum = 0;
            }
        }

        return String.valueOf(answer);
    }
}