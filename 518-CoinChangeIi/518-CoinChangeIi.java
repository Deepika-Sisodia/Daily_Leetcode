// Last updated: 12/28/2026, 3:32:55 PM
class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];

        for(int[] i: dp){
            Arrays.fill(i,-1);
        }

        return coin(amount,coins,0,dp);
    }

    public int coin(int amount, int[] coins, int idx, int[][] dp){
        if(amount==0){
            return 1;
        }
        if(idx==coins.length){
            return 0;
        }

        if(dp[idx][amount]!=-1){
            return dp[idx][amount];
        }
        
        int inc = 0;

        if(amount>=coins[idx]){
            inc = coin(amount-coins[idx], coins, idx, dp);
        }

        int exc = coin(amount, coins, idx+1,dp);

        return dp[idx][amount] = inc+exc;
    }
}