class Solution {
    public int findCenter(int[][] edges) {
        int count1=0,count2=0,ans=0;
        int first=edges[0][0],sec=edges[0][1];
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<2;j++){
                if(edges[i][j]==first){
                    count1++;
                }else if(edges[i][j]==sec){
                    count2++;
                }
            }
        }
        if(count1>count2){
            ans=first;
        }
        else {
            ans=sec;
        }
        return ans;
    }
}