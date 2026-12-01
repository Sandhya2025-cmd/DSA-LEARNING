class Solution {
    public int findMaxK(int[] nums) {
      Arrays.sort(nums);
      int i=0,max=-1,j=nums.length-1;  
      while(i<j){
        if(nums[i]*-1 == nums[j]){
            return nums[j];
        }else if(nums[i]*-1 < nums[j]){
            j--;
        }else{
            i++;
        }
      }
      return -1;
    }
}