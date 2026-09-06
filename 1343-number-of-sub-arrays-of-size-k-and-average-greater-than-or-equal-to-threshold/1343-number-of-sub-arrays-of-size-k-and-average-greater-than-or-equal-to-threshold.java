class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0;
        int n=arr.length;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        if(check(sum,threshold,k)){
            count++;
        }
    
        for(int i=k;i<n;i++){
            sum=sum-arr[i-k]+arr[i];
            if(check(sum,threshold,k)){
            count++;
        }
        }
            return count;
    }
    public boolean check(int sum,int t,int k){
        if((sum/k)>=t){
            return true;
        }
        return false;
    }
}