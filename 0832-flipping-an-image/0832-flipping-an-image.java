class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int[][] res = new int[image.length][image[0].length];
        
        for(int i=0;i<image.length;i++){
            int n=image[i].length;
            for(int j=0;j<n;j++){
               res[i][j]=image[i][n-j-1]^1;
            }
        }
        return res;
    }
    
}