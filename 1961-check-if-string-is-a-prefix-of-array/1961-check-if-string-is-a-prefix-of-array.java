class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String a="";
        for(int i=0;i<words.length;i++){
            if(s.contains(a+words[i])){
                a+=words[i];
            }else{
                break;
            }
        }
        return a.equals(s);
    }
}