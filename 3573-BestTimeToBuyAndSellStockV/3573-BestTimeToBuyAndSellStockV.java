// Last updated: 12/28/2026, 3:13:36 PM
class Solution {
    Long[][][] dp;
    public long maximumProfit(int[] prices, int k) {
        dp = new Long[prices.length][k+1][3];

        return func(prices,k,0,0);
    }

    public long func(int[] prices, int k, int idx, int type){
        if (idx == prices.length) {
            return (type == 0) ? 0 : (long) -1e15;
        }

        if (k == 0) {
            return (type == 0) ? 0 : (long) -1e15;
        }
        if(dp[idx][k][type] != null){
            return dp[idx][k][type];
        }
        long profit = 0;
        if(type == 0){
            profit = Math.max(func(prices,k,idx+1,0), Math.max(-prices[idx] + func(prices,k,idx+1,1), prices[idx] + func(prices,k,idx+1,2)));
        }
        else if(type == 1){
            profit = Math.max(func(prices,k,idx+1,1), prices[idx] + func(prices,k-1,idx+1,0));
        }
        else{
            profit = Math.max(func(prices,k,idx+1,2), -prices[idx] + func(prices,k-1,idx+1,0));
        }

        return dp[idx][k][type] = profit;
    }
}