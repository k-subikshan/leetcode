class Solution {
    public String largestOddNumber(String num) {
        for(int i=num.length()-1;i>-1;i--){
            if((num.charAt(i) - '0') % 2==0){
                num=num.substring(0,i);
            }
            else{
                break;
            }
        }
        return num;
    }
}