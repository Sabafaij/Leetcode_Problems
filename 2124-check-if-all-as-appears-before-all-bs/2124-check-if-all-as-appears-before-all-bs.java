class Solution {
    public boolean checkString(String s) {
        boolean a_check=true;
        boolean b_check=true;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='a' && !b_check){
                return false;
            }
            if(ch=='b'){
                b_check=false;
            }
        }
        return true;
    }
}