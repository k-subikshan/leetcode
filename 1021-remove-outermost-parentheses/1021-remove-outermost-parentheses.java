class Solution {
    public String removeOuterParentheses(String s) {
        int a=0;
        String s1="";
        Stack<Character> a1=new Stack();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                a1.push('(');
                if(a!=0){
                s1+="(";
                }
                if(a==0){
                    a++;
                }
            }
            else{
                a1.pop();
                if(a1.isEmpty()){
                    a=0;
                }
                else{
                    s1+=")";
                }
            }
        }
        return s1;
    }
}