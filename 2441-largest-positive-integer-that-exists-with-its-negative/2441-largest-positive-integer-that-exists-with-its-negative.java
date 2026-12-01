class Solution {
    public int findMaxK(int[] nums) {
      Set<Integer> set = new HashSet<>();
      int max=0;
      for(int num:nums){
        set.add(num);
      }  
      for(int num : nums){
        if(set.contains(num*-1)){
            max = Math.max(Math.abs(num),max);
        }
      }
      return max==0? -1:max;
    }
}