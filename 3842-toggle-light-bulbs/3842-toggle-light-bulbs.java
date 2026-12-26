class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] onoff = new boolean[101];
        
        for (int bulb : bulbs) {
            onoff[bulb] = !onoff[bulb];
        }
        
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (onoff[i]) {
                ans.add(i);
            }
        }
        
        return ans;
    }
}