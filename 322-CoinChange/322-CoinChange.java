// Last updated: 1/1/2027, 7:54:03 PM
class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int max = amount+1;
        int[] dp = new int[max];
        Arrays.fill(dp,max);

        dp[0] = 0;
        for(int coin : coins){
            for(int j=coin; j<max; j++){
                dp[j] = Math.min(dp[j],dp[j-coin]+1);
            }
        }
        
        return dp[amount] > amount ? -1 : dp[amount];
    }
}