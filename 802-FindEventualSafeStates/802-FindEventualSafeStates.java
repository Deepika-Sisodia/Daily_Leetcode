// Last updated: 12/28/2026, 3:29:09 PM
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> revAdj = new ArrayList<>();
        for(int i=0; i<n; i++){
            revAdj.add(new ArrayList<>());
        }

        int[] indegree = new int[n];
        for(int u=0; u<n; u++){
            for(int v: graph[u]){
                revAdj.get(v).add(u);
                indegree[u]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> res = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int t = q.remove();
            res.add(t);

            for(int i: revAdj.get(t)){
                indegree[i]--;
                if(indegree[i]==0){
                    q.add(i);
                }
            }
        }
        Collections.sort(res);
        return res;
    }
}