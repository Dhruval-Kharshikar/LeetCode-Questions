class Solution {
    public String shortestBeautifulSubstring(String s, int k) {

        StringBuilder sb = new StringBuilder(s);

        StringBuilder str = new StringBuilder();
        int length = s.length();

        for (int i = 0; i < length; i++) {

            StringBuilder temp = new StringBuilder();

            int x = i;
            boolean notcomplete = false;
            int count = k;

            while(count>0){

                if(x >= length){
                    notcomplete = true;
                    break;
                }

                temp.append(sb.charAt(x));
                if(sb.charAt(x) == '1'){
                    count--;
                }
                x++;

            }


            for (int j = x-1; j < length; j++) {

                if(notcomplete){
                    break;
                }

                if( j!=x-1){

                    if(sb.charAt(j) == '1'){
                        break;
                    }
                    temp.append(sb.charAt(j));
                }
                
                // System.out.println(temp);

                if(str.length() != 0){
                    if(str.length() == temp.length()){
                        boolean flag = false;
                        for(int z=0; z < str.length(); z++){

                            int a = str.charAt(z) - '0';
                            int b = temp.charAt(z) - '0';

                            if(a > b){
                                flag = true;
                                break;
                            }
                            else if(a < b){
                                break;
                            }
                        }

                        if(flag){
                            str = new StringBuilder(temp);
                        }
                    }
                    else if(str.length() > temp.length()){
                        str = new StringBuilder(temp);
                    }
                    else{
                        break;
                    }
                }
                else{
                    str = new StringBuilder(temp);
                }
            }
        }

        return str.toString();
    }
}