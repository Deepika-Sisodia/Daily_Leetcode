// Last updated: 12/28/2026, 3:28:18 PM
class Solution {
    Integer[][] dp;
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        int sum = 0;

        dp = new Integer[n][n];

        for(int i: piles){
            sum += i;
        }

        int score = solve(piles,0,n-1);

        return score>sum/2;
    }

    public int solve(int[] piles, int i, int j){
        if(i>j){
            return 0;
        }
        if(dp[i][j]!=null) return dp[i][j];

        int take_i = piles[i] + Math.min(solve(piles,i+2,j),solve(piles,i+1,j-1));
        int take_j = piles[j] + Math.min(solve(piles,i+1,j-1), solve(piles,i,j-2));

        return dp[i][j] = Math.max(take_i,take_j);
    }
}