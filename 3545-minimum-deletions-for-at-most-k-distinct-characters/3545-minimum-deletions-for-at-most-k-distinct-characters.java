class Solution {
    public int minDeletion(String s, int k) {
        int[] temp=new int[26];
        for(int i=0;i<s.length();i++){
            temp[s.charAt(i)-'a']++;
        }
        int cnt=0,dt=0;
        Arrays.sort(temp);
        for(int i=25;i>=0;i--){
            if(k==0){
                cnt+=temp[i];
            }
            if(temp[i]>0 && k>0){
                k--;
            }
            
        }
        return cnt;
    }
}