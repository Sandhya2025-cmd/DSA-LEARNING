class Solution {
    int[] dp ;
    public int rob(int[] nums) {
       dp=new int[nums.length]; // 0 to n-1
       Arrays.fill(dp,-1);
       return loot(0,nums);
    }
    public int loot(int i,int[] arr){
        if(i>=arr.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int pick=arr[i]+loot(i+2,arr);
        int skip=loot(i+1,arr);
        dp[i]=Math.max(pick,skip);
        return dp[i];
    }
}