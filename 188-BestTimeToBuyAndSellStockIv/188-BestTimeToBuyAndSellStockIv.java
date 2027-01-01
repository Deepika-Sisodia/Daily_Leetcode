// Last updated: 1/1/2027, 7:57:20 PM
class Solution {
    // Integer[][] dp;
    public int maxProfit(int k, int[] prices) {
        // dp = new Integer[prices.length][2*k];

        // return func(prices,0,0,k);

        int n = prices.length;

        int[] dp = new int[2*k+1];

        for(int i=n-1; i>=0; i--){
            for(int j=2*k-1; j>=0; j--){
                if(j%2==0){
                    dp[j] = Math.max(-prices[i]+dp[j+1],dp[j]);
                }
                else{
                    dp[j] = Math.max(prices[i]+dp[j+1],dp[j]);
                }
            }
        }

        return dp[0];
    }

    // public int func(int[] arr, int idx, int trans, int k){
    //     if(idx==arr.length || trans==2*k){
    //         return 0;
    //     }

    //     if(dp[idx][trans] != null) return dp[idx][trans];

    //     if(trans % 2 == 0){
    //         return dp[idx][trans] = Math.max(-arr[idx] + func(arr,idx+1,trans+1,k), func(arr,idx+1,trans,k));
    //     }

    //     return dp[idx][trans] = Math.max(arr[idx] + func(arr,idx+1,trans+1,k), func(arr,idx+1,trans,k));
    // }
}