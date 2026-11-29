class Solution {
    public String finalString(String s) {
      String ans ="";
      for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='i'){
            StringBuilder reversed = new StringBuilder();
            for(int j=ans.length()-1;j>=0;j--){
                reversed.append(ans.charAt(j));
            }
            ans=reversed.toString();
        }else{
            ans+=s.charAt(i);
        }
      }
      return ans ;
    }
}