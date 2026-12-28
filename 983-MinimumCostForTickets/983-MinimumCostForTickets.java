// Last updated: 12/28/2026, 3:26:42 PM
class Solution {
    Integer[] dp;
    public int mincostTickets(int[] days, int[] costs) {
        dp = new Integer[days.length+1];
        return solve(days,costs,0);
    }
    public int solve(int[] arr, int[] cost, int idx){
        if(idx>=arr.length){
            return 0;
        }

        if(dp[idx] != null) return dp[idx];

        int day1 = cost[0] + solve(arr,cost,idx+1);

        int i = idx;
        while(i<arr.length && arr[i] < arr[idx] + 7){
            i++;
        }

        int day7 = cost[1] + solve(arr,cost,i);

        i = idx;
        while(i<arr.length && arr[i] < arr[idx] + 30){
            i++;
        }

        int day30 = cost[2] + solve(arr,cost,i);

        return dp[idx] = Math.min(day1,Math.min(day7,day30));
    }
}