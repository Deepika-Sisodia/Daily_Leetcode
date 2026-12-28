// Last updated: 12/28/2026, 3:12:31 PM
class Solution {
    public String largestEven(String s) {
        for(int i=s.length()-1; i>=0; i--){
            int val = s.charAt(i)-'0';
            if(val%2==0){
                return s.substring(0,i+1);
            }
        }

        return "";
    }
}