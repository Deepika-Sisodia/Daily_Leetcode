// Last updated: 12/28/2026, 3:21:36 PM
class Solution {
    Integer[][] dp;
    public int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);

        int[] arr = new int[cuts.length+2];
        arr[0] = 0;
        for(int i=1; i<=cuts.length; i++){
            arr[i] = cuts[i-1];
        }
        arr[arr.length-1] = n;

        dp = new Integer[arr.length][arr.length];

        return func(arr,1,arr.length-2);
    }

    public int func(int[] cuts, int i, int j){
        if(i>j) return 0;

        if(dp[i][j] != null) return dp[i][j];

        int mini = Integer.MAX_VALUE;

        for(int idx=i; idx<=j; idx++){
            int cost = cuts[j+1] - cuts[i-1] + func(cuts,i,idx-1) + func(cuts,idx+1,j);
            mini = Math.min(cost,mini);
        }

        return dp[i][j] = mini;
    }
}