// Last updated: 12/28/2026, 3:29:17 PM
class Solution {
    public int numTilings(int n) {
        int mod = 1_000_000_007;
        if(n<3) return n;

        int[] dp = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 5;
        for(int i=4; i<=n; i++){
            dp[i] = (2*dp[i-1] % mod + dp[i-3] % mod) % mod;
        }

        return dp[n];
    }
}