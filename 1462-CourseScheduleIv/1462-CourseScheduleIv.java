// Last updated: 12/28/2026, 3:22:05 PM
class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        int n = numCourses;
        boolean[][] graph = new boolean[n][n];
        for(int[] p: prerequisites){
            graph[p[0]][p[1]] = true;
        }

        for(int k=0; k<n; k++){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(graph[i][k] && graph[k][j]){
                        graph[i][j] = true;
                    }
                }
            }
        }

        List<Boolean> ans = new ArrayList<>();
        for(int[] q: queries){
            ans.add(graph[q[0]][q[1]]);
        }

        return ans;
    }
}