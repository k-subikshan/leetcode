class Solution {
    public String longestCommonPrefix(String[] strs) {
        int len=strs.length-1;
        String s="";
        for(int i=0;i<=strs[0].length()-1;i++){
            int k=0;
            for(int j=1;j<=len;j++){
                if(!strs[j].startsWith(String.valueOf(strs[0].charAt(i)))){
                    return s;
                }else{
                    strs[j]=strs[j].substring(1);
                   k++;
                }
            }
            if(k==len){
             s=s+String.valueOf(strs[0].charAt(i));
            }
        }
        return s;
    }
}