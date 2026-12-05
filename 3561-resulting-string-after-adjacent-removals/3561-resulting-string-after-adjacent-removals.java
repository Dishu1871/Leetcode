class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char curr = s.charAt(i);
            if (!st.isEmpty()) {
                int diff = Math.abs(curr - st.peek());
                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(s.charAt(i));
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}