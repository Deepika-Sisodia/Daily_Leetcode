// Last updated: 12/28/2026, 3:18:21 PM
class Solution {
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n];
        Arrays.fill(dp,-1);
        return solve(questions,0,n,dp);
    }

    public long solve(int[][] q, int i, int n, long[] dp){
        if(i>=n){
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }
        long taken = q[i][0] + solve(q,i+1+q[i][1],n,dp);
        long not_taken = solve(q,i+1,n,dp);

        return dp[i] = Math.max(taken,not_taken);
    }
}