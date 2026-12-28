// Last updated: 12/28/2026, 3:13:20 PM
class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n = landStartTime.length;
        int m = waterStartTime.length;
        int minTime = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                int lEnd = landStartTime[i] + landDuration[i];
                int wStart = Math.max(lEnd, waterStartTime[j]);
                int wEnd = wStart + waterDuration[j];
                minTime = Math.min(minTime, wEnd);

                int Wstartf = waterStartTime[j] + waterDuration[j];
                int lStart = Math.max(Wstartf, landStartTime[i]);
                int lEndf = lStart + landDuration[i];
                minTime = Math.min(minTime, lEndf);
            }
        }

        return minTime;
    }
}