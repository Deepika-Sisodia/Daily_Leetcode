// Last updated: 12/28/2026, 3:26:22 PM
class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] indegree = new int[n+1];

        for(int i=0; i<trust.length; i++){
            indegree[trust[i][1]]++;
            indegree[trust[i][0]]--;
        }

        for(int i=1; i<=n; i++){
            if(indegree[i]==n-1){
                return i;
            }
        }
        return -1;
    }
}