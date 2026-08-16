class Solution {
    public int maxDepth(String s) {
        int k=0;
        int max=0;
        for(String a:s.split("")){
            if(a.equals("(")){
                k++;
                max=Math.max(max,k);
            }
            else if(a.equals(")")){
                k--;
            }
           
        }
        return max;
    }
}