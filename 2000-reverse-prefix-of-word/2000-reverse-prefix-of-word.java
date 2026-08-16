class Solution {
    public String reversePrefix(String word, char ch) {
        Stack<String> a=new Stack<>();
        String q="";
        int a1=0;
        String h=String.valueOf(ch);
        if(!word.contains(h)){
            return word;
        }
        for(String w:word.split("")){
            if(!w.equals(h)&&a1==0){
                a.push(w);
            }
            else{
                q+=w;
                while(!a.isEmpty()){
                    q+=a.pop();
                }
                a1++;
            }
        }
        return q;
    }
}