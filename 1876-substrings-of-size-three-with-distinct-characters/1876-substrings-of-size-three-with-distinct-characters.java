class Solution {
    public int countGoodSubstrings(String s) {
        char[] c=s.toCharArray();
        int count=0;
        for(int i=0;i<=s.length()-3;i++){
            if(check(i,(i+3),s)){
                count++;
            }
        }
       return count;
    }
    public boolean check(int s,int e,String str){
        HashSet<Character> a=new HashSet<>();
        for(int i=s;i<e;i++){
            if(a.contains(str.charAt(i))){
                return false;
            }
            a.add(str.charAt(i));
        }
        return true;
    }
}