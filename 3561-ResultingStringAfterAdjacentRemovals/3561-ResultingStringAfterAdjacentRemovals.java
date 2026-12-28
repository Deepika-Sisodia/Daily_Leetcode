// Last updated: 12/28/2026, 3:13:42 PM
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(sb.length()>0){
                int last = sb.charAt(sb.length()-1);
                int diff = Math.abs(last-s.charAt(i));
                if(diff==1 || diff==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(s.charAt(i));
        } 

        return sb.toString();
    }
}