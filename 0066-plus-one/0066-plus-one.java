class Solution {
    public int[] plusOne(int[] digits) {
        int a=digits.length;
        digits[a-1]+=1;
        for(int i=a-1;i>=0;i--){
            if(digits[i]!=10){
                return digits;
            }
            else if((i-1)>=0){
                digits[i]=0;
                digits[i-1]+=1;
            }
            else{
                 int[] result = new int[a + 1];
               result[0]=1;
        return result;
            }
            
        }
        return digits;
    }
}