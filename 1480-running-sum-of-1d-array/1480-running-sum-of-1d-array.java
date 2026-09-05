class Solution {
    public int[] runningSum(int[] nums) {
        int sum=0;
        int n[]=new int[nums.length];
        int j=0;
        for(int i:nums){
            sum+=i;
            n[j]=sum;
            j++;
        }
        return n;
    }
}