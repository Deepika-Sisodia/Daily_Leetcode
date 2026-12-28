// Last updated: 12/28/2026, 3:29:54 PM
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        HashMap<Integer, HashMap<Integer, Integer>> adj = new HashMap<>();
        for(int i=1; i<=n; i++){
            adj.put(i,new HashMap<>());
        }

        for(int[] i: times){
            int u = i[0];
            int v = i[1];
            int w = i[2];

            adj.get(u).put(v,w);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((a,b)->(a.t - b.t));
        int[] time = new int[n+1];
        Arrays.fill(time,Integer.MAX_VALUE);

        time[k] = 0;
        pq.add(new Pair(0,k));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            int currT = curr.t;
            int currN = curr.s;

            if (currT > time[currN]) continue;

            for(int i: adj.get(currN).keySet()){
                if(currT+adj.get(currN).get(i)<time[i]){
                    time[i] = currT+adj.get(currN).get(i);
                    pq.add(new Pair(currT+adj.get(currN).get(i),i));
                }
            }
        }
        int ans = 0;
        for(int i=1; i<=n; i++){
            if(time[i]==Integer.MAX_VALUE) return -1;
            ans = Math.max(ans,time[i]);
        }

        return ans;
    }

    class Pair{
        int t;
        int s;
        Pair(int t, int s){
            this.t = t;
            this.s = s;
        }
    }
}