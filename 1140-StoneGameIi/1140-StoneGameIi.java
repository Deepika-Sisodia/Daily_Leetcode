// Last updated: 12/28/2026, 3:25:08 PM
class Solution {
    Integer[][] dp;
    public int stoneGameII(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n];
        dp = new Integer[n][n+1];

        suffix[n-1] = piles[n-1];
        for(int i=n-2; i>=0; i--){
            suffix[i] = suffix[i+1]+piles[i];
        }

        return solve(piles,0,1,suffix);
    }

    public int solve(int[] piles, int i, int m, int[] suffix){
        int n = piles.length;
        if(2*m >= n-i){
            return suffix[i];
        }

        if(dp[i][m] != null) return dp[i][m];

        int ans = 0;

        for(int x=1; x<=2*m; x++){
            ans = Math.max(ans, suffix[i] - solve(piles,i+x,Math.max(m,x), suffix));
        }

        return dp[i][m] = ans;
    }
}