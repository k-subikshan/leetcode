class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        int m=matrix[0].length;
        int l=0;
        int r=m*n-1;
        while(l<=r){
            int rmid=l+(r-l)/2;
            int row=rmid/m;
            int col=rmid%m;
            if(matrix[row][col]==target){
                return true;
            }
            if(matrix[row][col]>target){
                r=rmid-1;
            }
            else{
                l=rmid+1;
            }
            
        }
        return false;
    }
}