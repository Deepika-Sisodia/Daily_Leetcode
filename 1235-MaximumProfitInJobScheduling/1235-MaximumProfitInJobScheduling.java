// Last updated: 12/28/2026, 3:24:22 PM
class Solution {
    Integer[] dp;
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = profit.length;
        int[][] arr = new int[n][3];
        dp = new Integer[n];
        for(int i=0; i<n; i++){
            arr[i][0] = startTime[i];
            arr[i][1] = endTime[i];
            arr[i][2] = profit[i];
        }

        Arrays.sort(arr, (a,b)->a[0]-b[0]);

        return solve(arr,0,n);
    }

    public int solve(int[][] arr, int idx, int n){
        if(idx>=n){
            return 0;
        }
        if(dp[idx] != null) return dp[idx];

        int next = getNext(arr,idx+1,arr[idx][1],n);
        int taken = arr[idx][2] + solve(arr,next,n);
        int not_taken = solve(arr,idx+1,n);

        return dp[idx] = Math.max(taken, not_taken);
    }
    public int getNext(int[][] arr, int l, int target, int n){
        int r = n-1;
        int ans = n+1;
        while(l<=r){
            int mid = l + (r-l)/2;
            if(arr[mid][0]>=target){
                ans = mid;
                r = mid-1;
            }
            else{
                l = mid+1;
            }
        }

        return ans;
    }
}