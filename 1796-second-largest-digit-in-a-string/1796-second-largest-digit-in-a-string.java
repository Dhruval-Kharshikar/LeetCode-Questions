class Solution {
    public int secondHighest(String s) {
        
        int max = -1;
        int smax = -1;

        for(char ele : s.toCharArray()){

            int digit = ele - '0';

            if(digit <= 9 && digit >= 0){

                if(digit > max){
                    smax = max;
                    max = digit; 
                }
                else if(digit < max && digit > smax ){
                    smax = digit;
                }
            }
        }

        return smax;
    }
}