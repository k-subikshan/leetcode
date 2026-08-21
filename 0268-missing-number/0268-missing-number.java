class Solution {
    public int missingNumber(int[] nums) {
        int j=0;
        int count=0;
        for(int i:nums){
            count+=i;
            j++;
        }
        return j*(j+1)/2-count;
    }
}