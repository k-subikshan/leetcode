class Solution {
    List<List<Integer>> a1=new ArrayList<>();
    int sum=0;
    public int subsetXORSum(int[] nums) {
        sub(0,nums,0);
        return sum;
    }
    public void sub(int xor,int[] nums,int i){
        if(i==nums.length){
            sum+=xor;
            return;
        }
        sub(xor ^ nums[i], nums, i + 1);
        sub(xor, nums, i + 1);
    }
}