class Solution {
    int[] dp;
    public int minCostClimbingStairs(int[] cost) {
        dp = new int[cost.length];
        Arrays.fill(dp,-1);
        return Math.min(Mincost(0,cost),Mincost(1,cost));
    }
    public int Mincost(int i,int[] arr){
        if(i>=arr.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int step1 = arr[i]+Mincost(i+1,arr);
        int step2= arr[i]+Mincost(i+2,arr);
        return dp[i]=Math.min(step1,step2);
    }
}