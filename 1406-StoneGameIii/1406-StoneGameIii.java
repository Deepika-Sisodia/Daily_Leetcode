// Last updated: 12/28/2026, 3:22:37 PM
class Solution {
    Integer[] dp;
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        dp = new Integer[n];

        int res = solve(stoneValue,0);

        if(res>0) return "Alice";
        else if(res<0) return "Bob";
        else return "Tie";
    }

    public int solve(int[] piles, int i){
        int n = piles.length;

        if(i>=n) return 0;

        if(dp[i] != null) return dp[i];

        int ans = Integer.MIN_VALUE;

        ans =  Math.max(ans, piles[i] - solve(piles,i+1));

        if(i+1<n){
            ans =  Math.max(ans, piles[i]+piles[i+1] - solve(piles,i+2));
        }
        if(i+2<n){
            ans =  Math.max(ans, piles[i]+piles[i+1] + piles[i+2] - solve(piles,i+3));
        }

        return dp[i] = ans;
    }
}