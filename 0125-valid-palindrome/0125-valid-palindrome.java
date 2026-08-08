class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        s=s.trim();
        s=s.replaceAll("[^a-zA-Z0-9]", "");
        StringBuilder s2=new StringBuilder(s);
        StringBuilder s1=new StringBuilder(s);
        s1.reverse();
        if(s2.compareTo(s1)==0){
            return true; 
    }
    return false;
    }
};