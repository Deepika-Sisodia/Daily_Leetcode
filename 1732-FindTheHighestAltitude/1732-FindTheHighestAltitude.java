// Last updated: 12/28/2026, 3:20:38 PM
class Solution {
    public int largestAltitude(int[] gain) {
        int max = 0;

        int val = 0;

        int n = gain.length;

        for(int i=0; i<n; i++){
            val += gain[i];
            max = Math.max(max,val);
        }

        return max;
    }
}