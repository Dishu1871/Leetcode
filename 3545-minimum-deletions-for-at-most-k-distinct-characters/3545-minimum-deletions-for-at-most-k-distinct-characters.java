class Solution {
    public int minDeletion(String s, int k) {
        int[]frequency=new int[26];
        int distinct=0;
        for(int i=0;i<s.length();i++){
            int idx=s.charAt(i)-'a';
            if(frequency[idx]==0){
                distinct++;
            }
            frequency[idx]+=1;
        }
        if(distinct<=k)return 0;
        Arrays.sort(frequency);
        int deletion=0;
        for(int freq:frequency){
            if(freq>0 && distinct>k){
                deletion+=freq;
                distinct--;
            }
        }
        return deletion;
    }
}