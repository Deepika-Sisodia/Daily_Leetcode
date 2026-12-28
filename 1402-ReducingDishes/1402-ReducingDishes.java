// Last updated: 12/28/2026, 3:22:39 PM
class Solution {
    Integer[][] dp;
    public int maxSatisfaction(int[] satisfaction) {
        int n = satisfaction.length;
        dp = new Integer[n+1][n+1];

        Arrays.sort(satisfaction);
        return solve(satisfaction, 0 , 1);
    }

    public int solve(int[] arr, int idx, int time){
        if(idx>=arr.length){
            return 0;
        }

        if(dp[idx][time] != null) return dp[idx][time];

        int pick = time*arr[idx] + solve(arr,idx+1,time+1);
        int not_pick = solve(arr,idx+1,time);

        return dp[idx][time] = Math.max(pick,not_pick);
    }
}