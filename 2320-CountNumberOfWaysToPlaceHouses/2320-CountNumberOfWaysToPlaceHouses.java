// Last updated: 12/28/2026, 3:17:35 PM
class Solution {
    public int countHousePlacements(int n) {
        long MOD = 1000000007;
        long[] dp = new long[n+1];
        dp[0] = 1;
        dp[1] = 2;

        for(int i=2; i<=n; i++){
            dp[i] = (dp[i-1]+dp[i-2]) % MOD;
        }

        long ways = dp[n];
        
        return (int) ((ways*ways) % MOD);
    }
}