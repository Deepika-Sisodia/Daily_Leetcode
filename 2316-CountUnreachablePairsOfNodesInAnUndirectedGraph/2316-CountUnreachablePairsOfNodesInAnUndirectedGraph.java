// Last updated: 12/28/2026, 3:17:29 PM
class Solution {
    public long countPairs(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] i: edges){
            int u = i[0];
            int v = i[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        long totalPairs = (long) n*(n-1)/2;

        long reachablePairs = 0;

        for(int i=0; i<n; i++){
            if(!visited[i]){
                long size = dfs(i,adj,visited);
                reachablePairs += size*(size-1)/2;
            }
        }

        return totalPairs - reachablePairs;
    }

    public long dfs(int node, List<List<Integer>> adj, boolean[] visited){
        visited[node] = true;
        long count = 1;

        for(int nbr: adj.get(node)){
            if(!visited[nbr]){
                count += dfs(nbr,adj,visited);
            }
        }
        return count;
    }
}