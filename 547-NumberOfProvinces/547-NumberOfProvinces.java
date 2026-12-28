// Last updated: 12/28/2026, 3:32:24 PM
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for(int i=0; i<n; i++){
            if(!visited[i]){
                dfs(isConnected,i,visited);
                provinces++;
            }
        }
        return provinces;
    }

    public void dfs(int[][] isConnected, int idx, boolean[] visited){
        visited[idx] = true;

        for(int i=0; i<isConnected.length; i++){
            if(!visited[i] && isConnected[idx][i]==1){
                dfs(isConnected,i,visited);
            }
        }
    }
}