class Solution {
    public char findTheDifference(String s, String t) {
        if(s==""){
            return t.charAt(0);
        }
        char a = 0;

        for (int i = 0; i < s.length(); i++) {
            a ^= s.charAt(i);
            a ^= t.charAt(i);
        }

        a ^= t.charAt(t.length() - 1);

        return a;
    }
}