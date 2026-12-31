class Solution {
    public int maxLength(int[] nums) {
        int m=0,cnt=0;
        for(int i=0;i<nums.length;i++){
            int pro=1,gc=0,lc=1;
            for(int j=i;j<nums.length;j++){
                pro*=nums[j];
                gc=gcd(gc,nums[j]);
                lc=lcm(lc,nums[j]);
                if(pro==gc*lc){
                    m=Math.max(m,j-i+1);
                }
            }
        }
        return m;
    }
    int gcd(int a,int b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
    int lcm(int a, int b){
        if(a==0 || b==0) return 0;
        return (a/gcd(a,b))*b;
    }
}