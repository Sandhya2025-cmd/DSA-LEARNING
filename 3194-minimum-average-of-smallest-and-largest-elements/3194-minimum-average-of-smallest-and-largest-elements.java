class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        double avg=0,minAvg=Double.MAX_VALUE;
        int i=0,j=nums.length-1;
        while(i<j){
            avg =(double)(nums[i]+nums[j])/2;
            minAvg=Math.min(minAvg,avg);
            i++;
            j--;
        }
        return minAvg;
    }
}