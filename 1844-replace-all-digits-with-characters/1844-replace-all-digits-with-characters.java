class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        String ans="";
        for(int i=0;i<s.length();i++){
            if((s.charAt(i)-'0')>=0 && (s.charAt(i)-'0')<=26){
                ans+=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
            }else{
                ans+=(s.charAt(i));
            }
        }
        return ans;
    }
}