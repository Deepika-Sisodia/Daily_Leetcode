// Last updated: 1/1/2027, 7:53:28 PM
class Solution {
    Integer[][] dp;
    public int integerBreak(int n) {
        dp = new Integer[n+1][n+1];
        return solve(n,0,1);
    }

    public int solve(int n, int curr, int idx){
        if(curr==n){
            return 1;
        }

        if(curr>n){
            return 0;
        }

        if(dp[curr][idx]!=null){
            return dp[curr][idx];
        }

        int max = 0;
        for(int i=idx; i<=n-curr; i++){
            if(curr==0 && i==n) continue;
            int next = solve(n,curr+i,i);
            if(next!=0){
                max = Math.max(max,i*next);
            }

        }

        return dp[curr][idx] = max;
    }
}