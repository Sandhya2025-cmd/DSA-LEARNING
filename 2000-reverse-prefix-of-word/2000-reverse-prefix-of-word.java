class Solution {
    public String reversePrefix(String word, char ch) {
        int i=0,j=-1;

        for(int k=0;k<word.length();k++){
            if(word.charAt(k)==ch){
                j=k;
                break;
            }
        }
        if(j==-1) return word;

        StringBuilder s = new StringBuilder(word);
        while(i<j){
          char temp = s.charAt(i);
          s.setCharAt(i, s.charAt(j));
          s.setCharAt(j, temp);
          i++;
          j--;
        }

        return s.toString();
    }
}