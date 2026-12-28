// Last updated: 12/28/2026, 3:19:11 PM
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        HashMap<Integer,List<Integer>> map = new HashMap<>();
        // HashSet<Integer> visited = new HashSet<>();
        for(int i=0; i<n; i++){
            map.put(i,new ArrayList<>());
        }

        for(int i=0; i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            map.get(u).add(v);
            map.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        
        q.offer(source);
        visited[source] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            if(node==destination){
                return true;
            }
        
            for(int nbrs: map.get(node)){
                if(!visited[nbrs]){
                    visited[nbrs] = true;
                    q.offer(nbrs);
                }
            }
        }

        return false;

        // return hasPath(source,destination,map,visited);
    }
    
    // public boolean hasPath(int src, int des, HashMap<Integer,List<Integer>> map, HashSet<Integer> visited){
    //     if(src==des){
    //         return true;
    //     }

    //     visited.add(src);
    //     for(int nbrs: map.get(src)){
    //         if(!visited.contains(nbrs)){
    //             boolean ans = hasPath(nbrs,des,map,visited);
    //             if(ans){
    //                 return ans;
    //             }
    //         }
    //     }

    //     return false;
    // }
}