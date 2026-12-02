class Solution {
    public String reversePrefix(String word, char ch) {
        int i=0,j=word.indexOf(ch);
        String ans = "";
        for(int k=0;k<word.length();k++){
            if(word.charAt(k)==ch){
                j=k;
                break;
            }
        }
        ans+=word.substring(j+1);

        while(i<=j){
          ans=word.charAt(i)+ans;
          i++;
        }

        return ans;
    }
}