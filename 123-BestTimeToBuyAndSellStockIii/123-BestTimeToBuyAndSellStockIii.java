// Last updated: 1/1/2027, 7:59:30 PM
class Solution {
    //Integer[][][] dp;
    public int maxProfit(int[] prices) {
        // dp = new Integer[prices.length][2][3];
        // return func(prices,0,1,2);
        // int n = prices.length;
        // int[][][] dp = new int[n+1][2][3];

        // for(int idx=n-1; idx>=0; idx--){
        //     for(int buy=0; buy<=1; buy++){
        //         for(int cap=1; cap<=2; cap++){
        //             int profit = 0;
        //             if(buy==1){
        //                 profit = Math.max(-prices[idx] + dp[idx+1][0][cap],dp[idx+1][1][cap]);
        //             }
        //             else{
        //                 profit = Math.max(prices[idx] + dp[idx+1][1][cap-1],dp[idx+1][0][cap]);
        //             }

        //             dp[idx][buy][cap] = profit;
        //         }
        //     }
        // }

        // return dp[0][1][2];

        int n = prices.length;

        int[][] dp = new int[n+1][2*2+1];

        for(int i=n-1; i>=0; i--){
            for(int j=2*2-1; j>=0; j--){
                if(j%2==0){
                    dp[i][j] = Math.max(-prices[i]+dp[i+1][j+1],dp[i+1][j]);
                }
                else{
                    dp[i][j] = Math.max(prices[i]+dp[i+1][j+1],dp[i+1][j]);
                }
            }
        }

        return dp[0][0];
    }

    // public int func(int[] arr, int idx, int buy, int cap){
    //     if(cap==0) return 0;
    //     if(idx>=arr.length) return 0;

    //     if(dp[idx][buy][cap] != null) return dp[idx][buy][cap];

    //     int profit = 0;

    //     if(buy==1){
    //        profit = Math.max(-arr[idx] + func(arr,idx+1,0,cap), func(arr,idx+1,1,cap)); 
    //     }
    //     else{
    //         profit = Math.max(arr[idx] + func(arr,idx+1,1,cap-1), func(arr,idx+1,0,cap));
    //     }

    //     return dp[idx][buy][cap] = profit;
    // }
}