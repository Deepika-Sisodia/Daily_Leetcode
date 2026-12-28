// Last updated: 12/28/2026, 3:28:07 PM
class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] i: dislikes){
            int u = i[0];
            int v = i[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] color = new int[n+1];
        for(int i=1; i<=n; i++){
            if(color[i]!=0) continue;

            Queue<Integer> q = new LinkedList<>();
            q.offer(i);
            color[i] = 1;

            while(!q.isEmpty()){
                int curr = q.poll();

                for(int nbr: adj.get(curr)){
                    if(color[nbr]==0){
                        color[nbr] = -color[curr];
                        q.offer(nbr);
                    }
                    else if(color[nbr]==color[curr]){
                        return false;
                    }
                }
            }
        }

        return true;
    }
}