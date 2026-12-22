class Solution {
    public int minDeletion(String s, int k) {

        char[] freq = new char[26];

        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;

        for(int ele : freq){
            if(ele > 0) distinct++;
        }

        if(distinct <= k) return 0;

        Arrays.sort(freq);

        int min = 0;

        for(int i : freq){
            if(distinct > k ){
                if(i > 0) distinct -= 1;
                min+=i;
            }
        }

        return min;
    }
}