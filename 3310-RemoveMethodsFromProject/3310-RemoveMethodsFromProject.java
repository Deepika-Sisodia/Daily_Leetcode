// Last updated: 12/28/2026, 3:15:11 PM
class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0; i<n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] arr : invocations){
            int u = arr[0];
            int v = arr[1];
            graph.get(u).add(v);
        }

        boolean[] susp = new boolean[n];

        Queue<Integer> q = new LinkedList<>();
        q.offer(k);
        susp[k] = true;

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int next : graph.get(curr)){
                if(!susp[next]){
                    susp[next] = true;
                    q.offer(next);
                }
            }
        }

        
        for(int[] arr : invocations){
            int u = arr[0];
            int v = arr[1];

            if(!susp[u] && susp[v]){
                List<Integer> ans = new ArrayList<>();
                for(int i=0; i<n; i++){
                    ans.add(i);
                }

                return ans;
            }
        }

        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(!susp[i]){
                ans.add(i);
            }
        }

        return ans;
    }
}