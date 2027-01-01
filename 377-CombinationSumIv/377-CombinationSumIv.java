// Last updated: 1/1/2027, 7:52:53 PM
class Solution {
    Integer[] dp;
    public int combinationSum4(int[] nums, int target) {
        dp = new Integer[target+1];

        return solve(nums, target, 0);

    }

    public int solve(int[] nums, int target, int curr){
        if(target == curr){
            return 1;
        }

        if(curr>target){
            return 0;
        }

        if(dp[curr]!=null) return dp[curr];


        int ans = 0;

        for(int i=0; i<nums.length; i++){
            ans = ans + solve(nums, target, curr+nums[i]);
        }

        return dp[curr] = ans;

    }
}