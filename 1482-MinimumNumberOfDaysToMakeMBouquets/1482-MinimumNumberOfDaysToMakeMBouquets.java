// Last updated: 12/28/2026, 3:21:50 PM
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if(m*k>n){
            return -1;
        }    


        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            max = Math.max(max,bloomDay[i]);
            min = Math.min(min,bloomDay[i]);
        }

        int lo = min;
        int hi = max;
        int ans = -1;

        while(lo<=hi){
            int mid = lo+(hi-lo)/2;

            if(canMake(bloomDay,k,m,mid)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }
        return ans;
    }

    public boolean canMake(int[] arr, int k, int m, int day){
        int flowers = 0;
        int bouquets = 0;
        for(int i: arr){
            if(day>=i){
                flowers++;
                if(flowers==k){
                    bouquets++;
                    flowers=0;
                }
            }
            else{
                flowers=0;
            }
        }

        return bouquets>=m;
    }
}