class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            if(check(arr[l])&&check(arr[r])){
                char c=arr[l];
                arr[l]=arr[r];
                arr[r]=c;
                r--;
                l++;
            }
            else if(check(arr[l])&&!check(arr[r])){
                r--;
            }
            else{
                l++;
            }
        }
            return new String(arr);
        }
    
    public boolean check(char a){
        if(a=='A'||a=='E'||a=='I'||a=='O'||a=='U'||a=='a'||a=='e'||a=='u'||a=='i'||a=='o'){
            return true;
            }
            return false;
    }
}