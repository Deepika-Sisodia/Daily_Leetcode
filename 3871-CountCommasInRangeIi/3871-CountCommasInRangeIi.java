// Last updated: 12/28/2026, 3:12:10 PM
class Solution {
    public long countCommas(long n) {
        long start = 1000, ans = 0, commas = 1;
        while(start<=n){
            long end = start*1000-1;
            if(end<start){
                end = Long.MAX_VALUE;
            }
            long count = Math.min(n, end)-start+1;
            ans += count*commas;

            if(start>n/1000) break;

            start *= 1000;
            commas++;
        }

        return ans;
    }
}