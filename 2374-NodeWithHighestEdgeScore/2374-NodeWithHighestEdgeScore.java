// Last updated: 12/28/2026, 3:17:09 PM
class Solution {
    public int edgeScore(int[] edges) {
        int n = edges.length;
        long[] score = new long[n];
        for(int i=0; i<n; i++){
            score[edges[i]] += i;
        }

        long max = -1;
        int res = 0;
        for(int i=0; i<n; i++){
            if(max<score[i]){
                max = score[i];
                res = i;
            }
        }
        return res;
    }
}