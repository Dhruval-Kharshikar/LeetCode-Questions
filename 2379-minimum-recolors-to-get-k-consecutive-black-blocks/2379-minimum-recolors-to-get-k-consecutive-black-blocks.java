class Solution {
    public int minimumRecolors(String blocks, int k) {
        
        int count = Integer.MAX_VALUE;
        int start = 0;
        int end = k - 1;
        int black = 0;
        
        for(int i=0; i<blocks.length(); i++){

            if( blocks.charAt(i) == 'B') black++;

            if( i == end) {
                int number = k - black;
                count = Math.min(count, number);

                if(blocks.charAt(start)=='B') black--;
                start++;
                end++; 
            }
        }

        return count;
    }
}