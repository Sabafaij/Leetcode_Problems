class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        char curr='a';
        for(char ch:s.toCharArray()){
            if(Character.isLetter(ch)){
                sb.append(ch);
                curr=ch;
            }
            else{
                int temp=((curr-'a')+(ch-'0'))%27;
                sb.append((char)('a'+temp));
            }
        }
        return sb.toString();
    }
}