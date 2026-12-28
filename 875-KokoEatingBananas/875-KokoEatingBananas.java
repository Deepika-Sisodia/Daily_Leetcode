// Last updated: 12/28/2026, 3:28:23 PM
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);

        int n = piles.length;
        int lo = 1, hi = piles[n-1];
        int ans = 0;

        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(isPossible(piles,mid,h)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] arr, int k, int hours){
        int h = 0;
        for(int i=0; i<arr.length; i++){
            h += Math.ceil((double) arr[i]/(double) k);
        }

        return h<=hours;
    }
}