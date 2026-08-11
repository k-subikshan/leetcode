class Solution {
    public void reverseString(char[] s) {
        int l=0;
        int n=s.length;
        int r=n-1;
        while(l<(n/2)){
            char ch=s[l];
            s[l]=s[r];
            s[r]=ch;
            l++;
            r--;
        }
    }
}