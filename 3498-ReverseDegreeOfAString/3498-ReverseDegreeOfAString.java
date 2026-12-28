// Last updated: 12/28/2026, 3:13:59 PM
class Solution {
    public int reverseDegree(String s) {
        int n = s.length();
        int ans = 0;

        for(int i=0; i<n; i++){
            int val = s.charAt(i) - 'a';
            int rev = 26 - val;

            ans += (rev)*(i+1);
        }

        return ans;
    }
}