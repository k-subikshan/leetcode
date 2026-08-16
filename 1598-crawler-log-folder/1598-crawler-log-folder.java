class Solution {
    public int minOperations(String[] logs) {
        int a=0;
        for(String s:logs){
            if(s.equals("../")){
                if((a-1)>=0){
                a--;
                }
            }
            else if(!s.equals("./")){
                a++;
            }
        }
        return a;
    }
}