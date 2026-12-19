class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        int j = 0;
        int k = 0;

        for(int i=0; i<s.length(); i++){
            if(j == words[k].length()){
                k++;
                j = 0;
            }
            if(k >= words.length){
                return false;
            }
            if(s.charAt(i) != words[k].charAt(j)){
                return false;
            }
            j++;
        }
    
        if(j-1 != words[k].length() - 1){
            return false;
        }

        return true;
    }
}