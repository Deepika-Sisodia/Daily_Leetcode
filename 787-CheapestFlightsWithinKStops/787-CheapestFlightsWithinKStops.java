// Last updated: 12/28/2026, 3:29:23 PM
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        HashMap<Integer, HashMap<Integer, Integer>> adj = new HashMap<>();
        for(int i=0; i<n; i++){
            adj.put(i, new HashMap<>());
        }

        for(int[] i : flights){
            int u = i[0];
            int v = i[1];
            int w = i[2];
            adj.get(u).put(v,w);
        }

        Queue<Val> q = new LinkedList<>();
        q.add(new Val(0,src,0));

        int[] dis = new int[n];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[src] = 0;

        while(!q.isEmpty()){
            Val curr = q.remove();
            int stops = curr.s;
            int node = curr.n;
            int cost = curr.c;

            if(stops>k) continue;

            for(int i: adj.get(node).keySet()){
                int newC = adj.get(node).get(i);

                if(cost+newC < dis[i] && stops<=k){
                    dis[i] = cost+newC;
                    q.add(new Val(stops+1,i,cost+newC));
                }
            }
        }

        if(dis[dst]==Integer.MAX_VALUE) return -1;
        return dis[dst];
    }

    class Val{
        int s;
        int n;
        int c;
        Val(int s, int n, int c){
            this.s = s;
            this.n = n;
            this.c = c;
        }
    }
}