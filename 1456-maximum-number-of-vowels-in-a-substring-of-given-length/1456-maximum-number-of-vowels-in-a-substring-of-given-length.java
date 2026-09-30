class Solution {
    public int maxVowels(String s, int k) {
        
        int start = 0;
        int end = k - 1;
        int vowels = 0;
        int maxvow = 0;

        for(int i=0; i<s.length(); i++){

            if("aeiou".contains(String.valueOf(s.charAt(i)))){
                vowels++;
            }

            if( i == end){

                maxvow = Math.max(vowels, maxvow);

                if("aeiou".contains(String.valueOf(s.charAt(start)))){
                    vowels--;
                }
                start++;
                end++;
            }
        }

        return maxvow;
    }
}