class Solution {
    int[] dp;
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        return Math.max(loot(0,n-2,nums),loot(1,n-1,nums));
    }
    public int loot(int s,int e,int[] nums){
        int prev=0,prev2=0;
        for(int i=s;i<=e;i++){
            int pick=nums[i]+prev2;
            int skip=prev;
            int curr=Math.max(pick,skip);
            prev2=prev;
            prev=curr;
        }
        return prev;
    }
}