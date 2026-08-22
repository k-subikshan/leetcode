class Solution {
    public int[] sortedSquares(int[] nums) {
        PriorityQueue<Integer> a=new PriorityQueue<>();
        for(int i:nums){
            a.offer(i*i);
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=a.poll();
        }
        return nums;
    }
}