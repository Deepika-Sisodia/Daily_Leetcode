// Last updated: 12/28/2026, 3:28:15 PM
class Solution {
    Integer[][][] dp;
    int mod = 1_000_000_007;
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        dp = new Integer[profit.length][minProfit+1][n+1];
        return solve(n,profit,group,minProfit,0,0,0);
    }

    public int solve(int n, int[] profit, int[] group, int minProfit, int idx, int val, int people){
        val = Math.min(val, minProfit);
        if(idx==profit.length){
            if(val>=minProfit){
                return 1;
            }
            else{
                return 0;
            }
        }

        if(dp[idx][val][people] != null) return dp[idx][val][people];
        
        int not_take = solve(n,profit,group,minProfit,idx+1,val,people);
        int take = 0;
        if(people + group[idx] <= n){
            take = solve(n,profit,group,minProfit,idx+1,val+profit[idx],people+group[idx]);
        }

        return dp[idx][val][people] = (not_take + take) % mod;
    }
}