class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i=i+2){
            char ch=s.charAt(i);
            sb.append(ch);
           if(i + 1 < s.length() && Character.isDigit(s.charAt(i+1))){
                sb.append((char)(ch + (s.charAt(i+1) - '0')));
            }
        }
        return sb.toString();
    }
}