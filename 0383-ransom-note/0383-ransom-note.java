class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> a=new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            if(a.containsKey(ransomNote.charAt(i))){
                a.put(ransomNote.charAt(i),a.get(ransomNote.charAt(i))+1);
                continue;
            }
            a.put(ransomNote.charAt(i),1);
        }
        for(int i=0;i<magazine.length();i++){
            if(a.containsKey(magazine.charAt(i))){
                a.put(magazine.charAt(i),a.get(magazine.charAt(i))-1);
                if(a.get(magazine.charAt(i))==0){
                    a.remove(magazine.charAt(i));
                }
                continue;
            }
         
        }
        return a.size()==0;
    }
}