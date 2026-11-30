class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int[][] res = new int[image.length][image[0].length];
        for(int i=0;i<image.length;i++){
            int l=0,r=image[i].length-1;
            while(l<=image[i].length-1 && r>=0){
                if(image[i][l]==1){
                    res[i][r]=0;
                }         
                else{
                    res[i][r]=1;
                }
                l++;
                r--;
            }
        }
        return res;
    }
    
}