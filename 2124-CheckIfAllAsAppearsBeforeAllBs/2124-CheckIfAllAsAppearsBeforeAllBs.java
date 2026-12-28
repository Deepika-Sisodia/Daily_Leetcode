// Last updated: 12/28/2026, 3:18:29 PM
class Solution {
    public boolean checkString(String s) {
        int n = s.length();

        for(int i=0; i<n-1; i++){
            char a = s.charAt(i);
            char b = s.charAt(i+1);
            if(a>b){
                return false;
            }
        }

        return true;
    }
}