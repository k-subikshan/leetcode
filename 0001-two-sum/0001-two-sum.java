class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> a=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            
            int s=target-nums[i];
            if(a.containsKey(s)){
                return new int[]{a.get(s),i};
            }
            a.put(nums[i],i);
        }
        return new int[]{};
    }
}