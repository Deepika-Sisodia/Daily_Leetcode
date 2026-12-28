// Last updated: 12/28/2026, 3:28:52 PM
class Solution {
    List<Integer> adj[];
    int count[];
    int res[];

    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        
        adj = new ArrayList[n];
        count = new int[n];
        res = new int[n];

        for(int i=0;i<n;i++){
            adj[i] = new ArrayList<>();
            count[i] = 1;
        }

        for(int e[] : edges){
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }

        dfs(n,0,-1);
        dfs2(n,0,-1);

        return res;
    }

    private void dfs(int n,int i,int p){
        for(int c : adj[i]){
            if(c == p)
                continue;;
            
            dfs(n,c,i);

            count[i] += count[c];
            res[i] += res[c] + count[c];
        }
    }

    private void dfs2(int n,int i,int p){
        for(int c :  adj[i]){
            if(c == p)
                continue;
            
            res[c] = res[i] - count[c] + (n - count[c]);
            dfs2(n,c,i);
        }
    }
}