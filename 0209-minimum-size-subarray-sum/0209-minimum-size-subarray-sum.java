class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
int sum = 0;
int minimum_count = Integer.MAX_VALUE;

for (int right = 0; right < nums.length; right++) {

    sum += nums[right];

    while (sum >= target) {

        minimum_count = Math.min(
            minimum_count,
            right - left + 1
        );

        sum -= nums[left];
        left++;
    }
}
return (minimum_count==Integer.MAX_VALUE)?0:minimum_count;
    }
    
}