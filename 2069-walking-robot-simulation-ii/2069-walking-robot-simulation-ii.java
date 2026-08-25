class Robot {

    int width = -1;
    int height = -1;
    String dir = "East";
    int x = 0;
    int y = 0;

    public Robot(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    public void step(int num) {

        int perimeter = 2 * (width - 1) + 2 * (height - 1);
        num = num%perimeter;

        if (num == 0 && x == 0 && y == 0) {
            dir = "South";
        }

        while(num > 0){

            if(dir.equals("East")){
                if(x < width - 1){
                    x++;
                }else{
                    y++;
                    dir = "North";
                }
            }
            else if(dir.equals("North")){
                if(y < height - 1){
                    y++;
                }else{
                    x--;
                    dir = "West";
                }
            }
            else if(dir.equals("West")){
                if(x > 0){
                    x--;
                }else{
                    y--;
                    dir = "South";
                }
            }
            else if(dir.equals("South")){
                if(y > 0){
                    y--;
                }else{
                    x++;
                    dir = "East";
                }
            }
            num--;
        }
    }
    
    public int[] getPos() {
        return new int[]{x , y};
    }
    
    public String getDir() {
        return dir;
    }
}

/**
 * Your Robot object will be instantiated and called as such:
 * Robot obj = new Robot(width, height);
 * obj.step(num);
 * int[] param_2 = obj.getPos();
 * String param_3 = obj.getDir();
 */