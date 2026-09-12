class Solution {
    public boolean isPalindrome(String s) {
        if(s.charAt(0)==' '&&s.length()==1){
            return true;
        }
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            if(check(s.charAt(l))){
                l++;
            }
            else if(check(s.charAt(r))){
                r--;
            }
            else if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))){
                return false;
            }
            else{
            l++;
            r--;}
        }
        return true;
    }
    public boolean check(char a){
        if(!Character.isDigit(a)&&!Character.isLetter(a)){
            return true;
        }
        return false;
    }
};