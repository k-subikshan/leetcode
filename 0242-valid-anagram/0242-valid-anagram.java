class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> a=new HashMap<>();
        HashMap<Character,Integer> a1=new HashMap<>();
        for(int i=0;i<t.length();i++){
            if(a.containsKey(s.charAt(i))){
                a.put(s.charAt(i),a.get(s.charAt(i))+1);
            }
            else{
                a.put(s.charAt(i),1);
            }
            if(a1.containsKey(t.charAt(i))){
                a1.put(t.charAt(i),a1.get(t.charAt(i))+1);
            }
            else{
                a1.put(t.charAt(i),1);
            }
        }
        return a.equals(a1);
    }
}