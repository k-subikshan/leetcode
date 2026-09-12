class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        if(x>=0 && x<10){
            return true;
        }
        if(x%10==0){
            return false;
        }
        int rev=0;
        int pal=x;
        while(x>0){
            rev=rev*10+x%10;
            x/=10;}
  
         return pal==rev;
        
        
    }
}