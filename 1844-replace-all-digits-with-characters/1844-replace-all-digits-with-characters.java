class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int shift=s.charAt(i)-'0';
            shift%=26;
            char c=(char)((int)s.charAt(i-1)+shift);
            sb.append(c);
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}