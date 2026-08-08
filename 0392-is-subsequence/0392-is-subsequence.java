class Solution {
    public boolean isSubsequence(String s, String t) {
        HashMap<Integer,Character> a=new HashMap<>();
        if(s.equals("")){
            return true;
        }
        for(int i=0;i<s.length();i++){
            a.put(i+1,s.charAt(i));
        }
        int j=1;
        for(int i=0;i<t.length();i++){
            if(t.charAt(i)==a.get(j)){
                a.remove(j);
                j++;
            }
            if(a.isEmpty()){
                return true;
            }
        }
        return false;
    }
}