class Solution {
    public int firstMatchingIndex(String s) {
       for(int i=0;i<=s.length()/2;i++){
        int x=i==0?0:i;
        if(s.charAt(i)==s.charAt(s.length()-x-1))return i;
       } 
       return -1;
    }
}