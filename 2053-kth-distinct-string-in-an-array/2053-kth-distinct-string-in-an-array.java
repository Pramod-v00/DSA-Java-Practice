class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> st =new HashSet<>();
        Set<String> st1 =new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!st.contains(arr[i]) && !st1.contains(arr[i])){
                st.add(arr[i]);
            }else{
                st.remove(arr[i]);
                st1.add(arr[i]);
            }
        }
        for(int i=0;i<arr.length;i++){
            
            if(st.contains(arr[i]) && k==1){
                return arr[i];
            }
            if(k>1 && st.contains(arr[i])){
                k--;
            }
        }
        return "";
    }
}