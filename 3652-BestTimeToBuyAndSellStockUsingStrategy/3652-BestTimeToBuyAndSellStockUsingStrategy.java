// Last updated: 12/28/2026, 3:13:17 PM
class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        int n = prices.length;
        long origPro = 0;
        for(int i=0; i<n; i++){
            origPro+=prices[i]*strategy[i];
        }

        long[] prefOrig = new long[n+1];
        long[] prefPrices = new long[n+1];

        for(int i=0; i<n; i++){
            prefOrig[i+1] = prefOrig[i] + (long) strategy[i]*prices[i];
            prefPrices[i+1] = prefPrices[i] + prices[i];
        }

        long bestGain = 0;
        int half = k/2;

        for(int l=0; l<=n-k; l++){
            long orig = prefOrig[l+k] - prefOrig[l]; 
            long halfsell = prefPrices[l+k] - prefPrices[l+half];

            long gain = halfsell - orig;
            bestGain = Math.max(bestGain,gain);
        }

        return origPro + bestGain;
    }
}