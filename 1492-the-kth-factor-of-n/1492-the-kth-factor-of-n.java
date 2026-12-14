class Solution {
    public int kthFactor(int n, int k) {
        ArrayList<Integer>factors=new ArrayList<>();

        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                factors.add(i);
            }
        }
        factors.add(n);
        return factors.size()<k?-1:factors.get(k-1);
    }
}