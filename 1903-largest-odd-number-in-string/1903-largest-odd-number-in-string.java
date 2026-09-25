class Solution {
    public String largestOddNumber(String num) {
        for(int i=num.length()-1;i>-1;i--){
            if((Integer.parseInt(String.valueOf(num.charAt(i))))%2==0){
                num=num.substring(0,i);
            }
            else{
                break;
            }
        }
        return num;
    }
}