class Solution {
    public void setZeroes(int[][] matrix) {
        int rn=matrix.length;
        int cn=matrix[0].length;
        boolean []r=new boolean[rn];
        boolean []c=new boolean[cn];
        for(int i=0;i<rn;i++){
            for(int j=0;j<cn;j++){
                if(matrix[i][j]==0){
                    r[i]=true;
                    c[j]=true;
                }
            }
        }
         for (int i = 0; i < rn; i++) {
            for (int j = 0; j < cn; j++) {
                if (r[i] || c[j]) {
                    matrix[i][j] = 0;
                }
            }
        }

    }
}