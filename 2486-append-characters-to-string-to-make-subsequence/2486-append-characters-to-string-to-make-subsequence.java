class Solution {
    public int appendCharacters(String s, String t) {
        int l=0,r=0,c=0;
        while(l<s.length() && r<t.length()){
            if(t.charAt(r)!=s.charAt(l)){
                c++;
                l++;
            }else{
                l++;
                r++;
            }
        }
        return t.length()-r;
    }
}