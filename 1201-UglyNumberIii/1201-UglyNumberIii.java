// Last updated: 12/28/2026, 3:24:39 PM
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab,c);

        long lo = 1, hi = 2000000000L;

        while(lo<hi){
            long mid = lo + (hi-lo)/2;

            long count = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;

            if(count<n){
                lo = mid + 1;
            }
            else{
                hi = mid;
            }
        }

        return (int) lo;
    }

    public long gcd(long a, long b){
        while(b!=0){
            long temp = b;
            b = a%b;
            a = temp;
        }

        return a;
    }

    public long lcm(long a, long b){
        return (a/gcd(a,b))*b;
    }
}