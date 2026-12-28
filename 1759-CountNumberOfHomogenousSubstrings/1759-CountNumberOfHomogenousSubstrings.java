// Last updated: 12/28/2026, 3:20:26 PM
class Solution {
    public int countHomogenous(String s) {
        int n = s.length();
        long ans = 0;
        long MOD = 1_000_000_007;
        int c = 1;
        for(int i=1; i<n; i++){
            if(s.charAt(i-1)==s.charAt(i)){
                c++;
            }
            else{
                ans = (ans + (long) c*(c+1)/2) % MOD;
                c=1;
            }
        }

        ans = (ans + (long) c*(c+1)/2) % MOD;

        return (int) ans;
    }
}