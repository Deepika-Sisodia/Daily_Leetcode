// Last updated: 12/28/2026, 3:11:56 PM
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i = 0, j = n-1;
        while(i<=j){
            char c1 = s.charAt(i);
            char c2 = s.charAt(j);
            if(c1 == c2){
                return i;
            }
            i++;
            j--;
        }

        return -1;
    }
}