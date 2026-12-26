class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       List<Integer> ans = new ArrayList<>();
       int[] count = new int[101];
       for(int i=0;i<bulbs.size();i++){
        count[bulbs.get(i)]++;
       } 
       for(int c=0;c<count.length;c++){
        if(count[c]%2!=0){
            ans.add(c);
        }
       }
       return ans;
    }
}