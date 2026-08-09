class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> a=new HashMap<>();
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        for(int i=0;i<n;i++){
            if(a.containsKey(nums[i])){
                a.put(nums[i],a.get(nums[i])+1);
                if(a.get(nums[i])>n/2){
                    return nums[i];
                }
            }
            else{
            a.put(nums[i],1);
            }
        }
        return 0;
    }
}