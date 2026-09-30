class Solution {
    public int countGoodSubstrings(String s) {

        if( s.length() < 3) return 0;

        int count = 0;
        int end = 2;
        int start = 0;
        int[] freq = new int[26];

        for(int i=0 ; i<s.length() ; i++){

            freq[s.charAt(i) - 'a']++;


            if( i == end){

                boolean flag = false;

                for(int j=0; j< freq.length; j++){
                    if(freq[j] >= 2){
                        flag = true;
                    }
                }

                freq[s.charAt(start) - 'a']--;
                if( !flag ) count++;
                start++;
                end++;
            }
        }

        return count;
    }
}