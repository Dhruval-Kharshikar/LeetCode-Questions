class Solution {
    public int maximumLengthSubstring(String s) {
        int count = 0;


        for(int i=0; i<s.length(); i++){

            int[] cnt= new int[26]; 
            int temp = 0;

            for(int j=i; j<s.length(); j++){

               cnt[s.charAt(j) - 'a']++;
               temp++;
               if(cnt[s.charAt(j) - 'a'] > 2) break;
                count = Math.max(temp, count);

            }
        }
        return count;
        
    }
}