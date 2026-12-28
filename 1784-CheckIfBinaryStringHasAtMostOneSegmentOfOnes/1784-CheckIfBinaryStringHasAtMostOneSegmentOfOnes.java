// Last updated: 12/28/2026, 3:20:13 PM
class Solution {
    public boolean checkOnesSegment(String s) {
        for(int i=1; i<s.length(); i++){
            if(s.charAt(i)=='1' && s.charAt(i-1)=='0'){
                return false;
            }
        }

        return true;
    }
}