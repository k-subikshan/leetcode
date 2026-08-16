class Solution {
    public int maxDepth(String s) {
        int k=0;
        int max=0;
        for(String a:s.split("")){
            if(a.equals("(")){
                k++;
            }
            else if(a.equals(")")){
                k--;
            }
            if(max<k){
                max=k;
            }
        }
        return max;
    }
}