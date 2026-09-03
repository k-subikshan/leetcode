class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> a=new HashSet<>();
        int []n=new int[Math.min(nums1.length,nums2.length)];
        for(int i:nums1){
            a.add(i);
        }
        int j=0;
        for(int i:nums2){
            if(a.contains(i)){
                a.remove(i);
                n[j]=i;
                j++;
            }
        }
        return  Arrays.copyOf(n, j);
    }
}