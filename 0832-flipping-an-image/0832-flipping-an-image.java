class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++){
            int l=0;
            int r=image[0].length-1;
            while(l<=r){
                int temp=(image[i][l]==0)?1:0;
                image[i][l]=(image[i][r]==0)?1:0;
                image[i][r]=temp;
                l++;
                r--;
            }
        }
        return image;
    }
}