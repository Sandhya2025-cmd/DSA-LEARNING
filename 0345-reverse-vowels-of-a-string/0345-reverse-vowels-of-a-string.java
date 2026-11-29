class Solution {
    public String reverseVowels(String s) {
       char[] arr = s.toCharArray();
       int i=0,j=s.length()-1;
       while(i<j){
         while(i<j &&  !isVowel(s.charAt(i))){
            i++;
         }
         while(i<j && !isVowel(s.charAt(j))){
            j--;
         }

            char ch=arr[i];
            arr[i]=arr[j];
            arr[j]=ch;
            i++;
            j--;
       } 
       String ans = new String(arr);
       return ans;
    }
    private boolean isVowel(char ch ){
        return "AEIOUaeiou".indexOf(ch)!=-1;
    }
}