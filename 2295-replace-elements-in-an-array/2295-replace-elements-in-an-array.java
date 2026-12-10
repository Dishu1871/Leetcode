class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int op[]:operations){
            int find=op[0];
            int val=op[1];
            int idx=mp.get(find);
            nums[idx]=val;
            mp.remove(find);
            mp.put(val,idx);
        }
        return nums;
    }
}