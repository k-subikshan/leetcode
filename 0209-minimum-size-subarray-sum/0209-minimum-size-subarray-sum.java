class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minimum_count=Integer.MAX_VALUE;
        int left=0;
        int current_sum=0;
        for(int right=0;right<nums.length;right++){
            current_sum+=nums[right];
            while(current_sum>=target){
                minimum_count=Math.min(right-left+1,minimum_count);
                current_sum-=nums[left];
                left++;
            }
        }
        return  (minimum_count==Integer.MAX_VALUE)?0:minimum_count;
    }
 
}