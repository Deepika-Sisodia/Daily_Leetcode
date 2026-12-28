// Last updated: 12/28/2026, 3:11:04 PM
class Solution {
    public long minInitialStrength(int[] monsters, int[][] boosts) {
        int n = monsters.length;

        long[] arr = new long[n+1];

        for(int[] b: boosts){
            arr[b[0]] += b[2];
            if(b[1]+1<n){
                arr[b[1]+1] -= b[2];
            }
        }

        long[] a = new long[n];
        long curr = 0;

        for(int i=0; i<n; i++){
            curr += arr[i];
            a[i] = curr;
        }

        long hi = 0;
        for(int x: monsters){
            hi += x;
        }

        long lo=0;
        long ans = hi;

        while(lo<=hi){
            long mid = lo + (hi-lo)/2;

            if(isPossible(mid,monsters, a)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return ans;
    }

    public boolean isPossible(long t, int[] arr, long[] a){
        long strength = t;

        for(int i=0; i<arr.length; i++){
            if(strength + a[i] < arr[i]){
                return false;
            }

            strength -= arr[i];

            if(strength < 0){
                strength = 0;
            }
        }

        return true;
    }
}