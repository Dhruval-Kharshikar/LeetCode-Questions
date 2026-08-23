class Solution {
    public boolean isPalindromic(String s) {

        StringBuilder binary = new StringBuilder();

        for(char c  : s.toCharArray()){
            int ascii = (int) c;
            StringBuilder temp = new StringBuilder();

            while(ascii > 0){
                temp.append(ascii%2);
                ascii /= 2;
            }
            temp.append("0");

            for(int i=temp.length()-1; i>=0; i--){
                binary.append(temp.charAt(i));
            }
        }

        return palindrome(binary);
    }
    public boolean palindrome(StringBuilder binary){

        int n = binary.length();
        for(int i=0; i<n; i++){
            if(binary.charAt(i) != binary.charAt(n - i - 1)) return false;
        }

        return true;
    }
}