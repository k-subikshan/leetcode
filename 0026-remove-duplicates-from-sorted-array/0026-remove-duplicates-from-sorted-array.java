class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> a=new HashSet<>();
        int a1=0;
        int j=0;
        for(int i:nums){
            if(a.contains(i)){
                continue;
            }
            a.add(i);
            a1++;
            nums[j]=i;
            j++;
        }
        return a1;
    }
}