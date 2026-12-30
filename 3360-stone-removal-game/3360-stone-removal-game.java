class Solution {
    public boolean canAliceWin(int n) {
        int alice=10,cnt=0;
        boolean flag=false;
        while(true){
            if(n-alice>=0){
                n-=alice;
                alice--;
                if(cnt%2==0){
                    flag=true;
                }else{
                    flag=false;
                }
                cnt++;
            }else{
                break;
            }
        }
        return flag;
    }
}