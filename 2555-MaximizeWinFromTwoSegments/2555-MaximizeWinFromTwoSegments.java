// Last updated: 12/28/2026, 3:16:38 PM
class Solution {
    public int maximizeWin(int[] prizePositions, int k) {
        int n = prizePositions.length;
        int[] best = new int[n];
        int left = 0, ans = 0;

        for(int i=0; i<n; i++){
            while(prizePositions[i]-prizePositions[left]>k){
                left++;
            }
            int curr = i - left + 1;

            // combine with previous best
            if (left > 0) {
                ans = Math.max(ans, curr + best[left - 1]);
            } else {
                ans = Math.max(ans, curr);
            }

            best[i] = Math.max(i > 0 ? best[i - 1] : 0, curr);
        }

        return ans;
    }
}