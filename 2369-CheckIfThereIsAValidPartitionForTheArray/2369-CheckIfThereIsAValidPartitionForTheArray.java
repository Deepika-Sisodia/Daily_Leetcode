// Last updated: 12/28/2026, 3:17:12 PM
class Solution {
    public boolean validPartition(int[] nums) {
        int n = nums.length;
        boolean[] dp = new boolean[n+1];
        dp[0] = true;

        for(int i=2; i<=n; i++){
            if(dp[i-2] && nums[i-2] == nums[i-1]){
                dp[i] = true;
            }

            if(!dp[i] && i>=3){
                if(dp[i-3] && nums[i-3]==nums[i-2] && nums[i-2]==nums[i-1]){
                    dp[i] = true;
                }
                if(!dp[i] && dp[i-3] && nums[i-3]+1 == nums[i-2] && nums[i-2]+1 == nums[i-1]){
                    dp[i] = true;
                }
            }
        }

        return dp[n];
    }
}