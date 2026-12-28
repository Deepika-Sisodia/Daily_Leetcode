// Last updated: 12/28/2026, 3:24:46 PM
class Solution {
    public String makeFancyString(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            int len = sb.length();

            if(len<=1 || !(sb.charAt(len-1)==c && sb.charAt(len-2)==c)){
                sb.append(c);
            }   
        }

        return sb.toString();
    }
}