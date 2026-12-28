// Last updated: 12/28/2026, 3:12:33 PM
class Solution {
    public int[] sumAndMultiply(String s, int[][] queries) {
        int n = s.length();
        long MOD = 1_000_000_007L;

        int[] ans = new int[queries.length];

        long[] prefixSum = new long[n+1];
        long[] prefixNum = new long[n+1];
        int[] count = new int[n+1];

        for(int i=0; i<n; i++){
            prefixSum[i+1] = prefixSum[i];
            prefixNum[i+1] = prefixNum[i];
            count[i+1] = count[i];

            int val = s.charAt(i)-'0';

            if(val!=0){
                prefixSum[i+1] += val;
                prefixNum[i+1] = (prefixNum[i+1]*10 + val) % MOD;
                count[i+1]++;
            }
        }

        for(int i=0; i<queries.length; i++){
            int l = queries[i][0];
            int r = queries[i][1];

            long sum = prefixSum[r+1] - prefixSum[l];

            int len = count[r+1] - count[l];

            long pow = modPow(10, len, MOD);
            long num = (prefixNum[r + 1] - (prefixNum[l] * pow) % MOD + MOD) % MOD;

            ans[i] = (int)((sum * num) % MOD);

        }

        return ans;
    }

    public long modPow(long base, int exp, long MOD){
        long res = 1;

        while(exp>0){
            if(exp % 2 == 1){
                res = (res*base) % MOD;
            }

            base = (base*base) % MOD;

            exp /= 2;
        }

        return res;
    }
}