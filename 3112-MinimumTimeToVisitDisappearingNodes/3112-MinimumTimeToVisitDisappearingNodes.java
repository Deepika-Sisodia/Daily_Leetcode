// Last updated: 12/28/2026, 3:15:25 PM
class Solution {
    public int[] minimumTime(int n, int[][] edges, int[] disappear) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] e: edges){
            adj.get(e[0]).add(new int[] {e[1],e[2]});
            adj.get(e[1]).add(new int[] {e[0],e[2]});
        }

        int[] dis = new int[n];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[0] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[0]-b[0]);
        pq.add(new int[] {0,0});

        while(!pq.isEmpty()){
            int[] curr = pq.remove();
            int time = curr[0];
            int node = curr[1];

            if(time>dis[node]) continue;

            if(time>=disappear[node]) continue;

            for(int[] nbrs : adj.get(node)){
                int nextNode = nbrs[0];
                int weight = nbrs[1];
                int newTime = weight+time;

                if(newTime<dis[nextNode] && newTime<disappear[nextNode]){
                    dis[nextNode] = newTime;
                    pq.add(new int[] {newTime,nextNode});
                }
            }
        }

        for(int i=0; i<n; i++){
            if(dis[i]==Integer.MAX_VALUE) dis[i]=-1;
        }

        return dis;
    }
}