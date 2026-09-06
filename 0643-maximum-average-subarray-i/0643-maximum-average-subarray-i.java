class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0.0;
        double mavg=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        mavg=sum/k;
        int n=nums.length;
        for(int i=k;i<n;i++){
            sum=sum-nums[i-k]+nums[i];
            mavg=Math.max(sum/k,mavg);
        }
        return mavg;
    }
}