class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue();
        for(int num:nums){
            pq.add(num);
            k--;
            if(k<0){
                pq.poll();
            }
        }
        return pq.poll();
    }
}