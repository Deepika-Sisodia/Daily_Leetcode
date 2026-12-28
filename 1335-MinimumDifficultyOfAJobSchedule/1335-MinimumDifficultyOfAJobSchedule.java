// Last updated: 12/28/2026, 3:23:17 PM
class Solution {
    Integer[][] dp;
    public int minDifficulty(int[] jobDifficulty, int d) {
        dp = new Integer[jobDifficulty.length][d+1];
        int ans = solve(jobDifficulty,d,0);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    public int solve(int[] arr, int d, int idx){
        if(d==1){
            int maxD = Integer.MIN_VALUE;

            for(int i=idx; i<arr.length; i++){
                maxD = Math.max(maxD, arr[i]);
            }

            return dp[idx][d] = maxD;
        }

        if(dp[idx][d] != null){
            return dp[idx][d];
        }

        int maxD = Integer.MIN_VALUE;
        int ans = Integer.MAX_VALUE;
        for(int i=idx; i<=arr.length-d; i++){
            maxD = Math.max(maxD,arr[i]);
            int result = maxD + solve(arr,d-1,i+1);
            ans = Math.min(result,ans);
        }

        return dp[idx][d] = ans;
    }
}