class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>mp=new HashMap<>();
        for(int num:nums){
            mp.put(num,mp.getOrDefault(num,0)+1);
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>(
            (a,b)->mp.get(a)-mp.get(b)
        );
        for(int key:mp.keySet()){
            pq.add(key);
            if(pq.size()>k){
                pq.poll();
            }
        }
        int i=0;
        int ans[]=new int[k];
        while(!pq.isEmpty()){
            ans[i++]=pq.poll();
        }
        return ans;
    }
}