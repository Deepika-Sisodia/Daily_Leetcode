// Last updated: 12/28/2026, 3:11:23 PM
class Solution {
    public long minEnergy(int n, int brightness, int[][] intervals) {
        if(brightness > n){
            return -1;
        }

        int covered = 0;
        int bulbs = 0;

        while(covered<brightness){
            bulbs++;
            covered+=3;
        }

        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));

        long time  = 0;

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i=1; i<intervals.length; i++){
            if(intervals[i][0] <= end+1){
                end = Math.max(end,intervals[i][1]);
            }
            else{
                time += (long) end-start+1;
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        time += (long) end - start + 1;

        return time*bulbs;
    }
}