class Solution {
    public int[] findErrorNums(int[] nums) {
       int i=0;
       while(i<nums.length){
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct]){
                int temp=nums[i];
                nums[i]=nums[correct];
                nums[correct]=temp;
            }
            else{
                i++;
            }
        }
        int r=0,m=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=j+1){
                r=nums[j];
                m=j+1;
                return new int[]{r,m};
            }
        }
       return new int[]{-1,-1};
    }
}