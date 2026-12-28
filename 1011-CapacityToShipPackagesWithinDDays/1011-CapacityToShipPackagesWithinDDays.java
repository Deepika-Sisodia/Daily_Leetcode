// Last updated: 12/28/2026, 3:26:17 PM
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int lo = 1, hi = 0;

        for(int i=0; i<n; i++){
            hi += weights[i];
        }

        int ans = 0;

        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(isPossible(weights,days,mid)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] arr, int days, int k){
        int curr = 0;
        int d = 1;

        for(int i=0; i<arr.length; i++){
            if(arr[i]>k){
                return false;
            }
            
            if(curr+arr[i]>k){
                curr = 0;
                d++;
            }
            curr += arr[i];
        }

        return d<=days;
    }
}