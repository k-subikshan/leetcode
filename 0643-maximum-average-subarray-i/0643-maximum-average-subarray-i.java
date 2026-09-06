class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0.0;
        double mavg=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        mavg=Math.max(sum/k,mavg);
        int n=nums.length;
        for(int i=k;i<n;i++){
            sum=sum-nums[i-k]+nums[i];
            mavg=Math.max(sum/k,mavg);
        }
        return mavg;
    }
}