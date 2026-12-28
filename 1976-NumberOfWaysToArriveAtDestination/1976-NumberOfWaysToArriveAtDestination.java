// Last updated: 12/28/2026, 3:19:28 PM
class Solution {
    static final int MOD = 1000000007;
    public int countPaths(int n, int[][] roads) {
        HashMap<Integer, HashMap<Integer, Integer>> adj = new HashMap<>();

        for(int i=0; i<n; i++){
            adj.put(i, new HashMap<>());
        }

        for(int[] i: roads){
            int u = i[0];
            int v = i[1];
            int w = i[2];
            adj.get(u).put(v,w);
            adj.get(v).put(u,w);
        }

        long[] dis = new long[n];
        Arrays.fill(dis, Long.MAX_VALUE);

        int[] ways = new int[n];
        Arrays.fill(ways,0);

        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((a,b)-> Long.compare(a.d,b.d));
        pq.add(new Pair(0,0));
        dis[0] = 0;
        ways[0] = 1;
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            long dist = curr.d;
            int node = curr.n;

            if(dist>dis[node]) continue;

            for(int i: adj.get(node).keySet()){
                int next = i;
                long newdis = adj.get(node).get(i)+dist;

                // first time shortest path
                if(newdis < dis[next]){
                    dis[next] = newdis;
                    pq.add(new Pair(newdis, next));
                    ways[next] = ways[node];
                }
                else if(newdis == dis[next]){
                    ways[next] = (ways[next]+ways[node]) % MOD;
                }
            }
            
        }

        return ways[n-1];
    }

    class Pair{
        long d;
        int n;
        Pair(long d, int n){
            this.d = d;
            this.n = n;
        }
    }
}