// Last updated: 1/1/2027, 7:59:32 PM
class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];
        // for(int[] i: dp){
        //     Arrays.fill(i,-1);
        // }

        // return func(prices,0,1,dp);
        dp[0][1] = 0;
        dp[0][0] = -prices[0];
        for(int i = 1; i < prices.length; i++){
    dp[i][1] = Math.max(
        dp[i-1][1],              // do nothing
        dp[i-1][0] + prices[i]   // sell today
    );

    dp[i][0] = Math.max(
        dp[i-1][0],              // hold
        dp[i-1][1] - prices[i]   // buy today
    );
}

        return dp[dp.length-1][1];
    }

    public int func(int[] prices, int idx, int buy, int[][] dp){
        if(idx==prices.length){
            return 0;
        }

        if(dp[idx][buy]!=-1){
            return dp[idx][buy];
        }

        int profit = 0;

        if(buy==1){
            profit = Math.max(-prices[idx]+func(prices,idx+1,0,dp), func(prices,idx+1,1,dp));
        }
        else{
            profit = Math.max(prices[idx]+func(prices,idx+1,1,dp),func(prices,idx+1,0,dp));
        }

        return dp[idx][buy] = profit;
    }
}