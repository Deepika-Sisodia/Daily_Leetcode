// Last updated: 1/1/2027, 7:51:48 PM
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);

        int curr = intervals[0][1];
        int ans = 0;
        for(int i=1; i<intervals.length; i++){
            if(curr>intervals[i][0]){
                curr = Math.min(curr,intervals[i][1]);
                ans++;
            }

            else{
                curr = intervals[i][1];
            }
        }

        return ans;
    }
}