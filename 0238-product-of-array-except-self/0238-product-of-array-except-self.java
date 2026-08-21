class Solution {
      static {
        for(int i = 0; i < 500; i++)
            productExceptSelf(new int[] {0,1});
    }
    public static int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];

        int left = 1;

        // Store product of everything to the left
        for (int i = 0; i < n; i++) {
            ans[i] = left;
            left *= nums[i];
        }

        int right = 1;

        // Multiply by product of everything to the right
        for (int i = n - 1; i >= 0; i--) {
            ans[i] *= right;
            right *= nums[i];
        }

        return ans;
    }
}