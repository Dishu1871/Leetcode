class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
        for(int ele:nums){
            if(Math.abs(ele)>max){
                secmax=max;
                max=Math.abs(ele);
            }else if(Math.abs(ele)>secmax){
                secmax=Math.abs(ele);
            }
        }
        return (long)max*secmax*100000;
    }
}