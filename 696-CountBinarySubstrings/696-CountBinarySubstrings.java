// Last updated: 12/28/2026, 3:30:25 PM
class Solution {
    public int countBinarySubstrings(String s) {
        int n = s.length();
        int curr = 1;
        int prev = 0;
        int count = 0;

        for(int i=1; i<n; i++){
            if(s.charAt(i)==s.charAt(i-1)){
                curr++;
            }
            else{
                count += Math.min(curr,prev);
                prev = curr;
                curr = 1;
            }
        }

        count += Math.min(prev,curr);

        return count;
    }
}