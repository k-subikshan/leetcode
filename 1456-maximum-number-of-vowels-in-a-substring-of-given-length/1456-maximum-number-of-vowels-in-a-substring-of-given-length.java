class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        char[] c=s.toCharArray();
        int mc=0;
        for(int i=0;i<k;i++){
            if(check(c[i])){
                count++;
            }
        }
        mc=Math.max(mc,count);
        for(int i=k;i<c.length;i++){
            if(check(c[i-k])){
                count--;
            }
            if(check(c[i])){
                count++;
            }
            mc=Math.max(mc,count);
        }
        return mc;
    }
    public boolean check(char c){
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
            return true;
        }
        return false;
    }
}