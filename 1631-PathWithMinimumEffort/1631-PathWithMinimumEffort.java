// Last updated: 12/28/2026, 3:21:11 PM
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int[][] dist = new int[n][m];
        for(int[] i: dist){
            Arrays.fill(i,Integer.MAX_VALUE);
        }
        int[] dr = {1,-1,0,0};
        int[] dc = {0,0,1,-1};
        PriorityQueue<Val> pq = new PriorityQueue<Val>((a,b)-> (a.diff-b.diff));
        dist[0][0] = 0;
        pq.add(new Val(0,0,0));

        while(!pq.isEmpty()){
            Val curr = pq.remove();
            int d = curr.diff;
            int r = curr.row;
            int c = curr.col;

            if(r==n-1 && c==m-1) return d;

            for(int i=0; i<4; i++){
                int newr = r+dr[i];
                int newc = c+dc[i];

                if(newr>=0 && newc>=0 && newr<n && newc<m){
                    int effort = Math.max(Math.abs(heights[r][c]-heights[newr][newc]),d);
                    if(effort<dist[newr][newc]){
                        dist[newr][newc] = effort;
                        pq.add(new Val(effort,newr,newc));
                    }
                }
            }
        }
        return 0;
    }

    class Val{
        int diff;
        int row;
        int col;
        Val(int diff, int row, int col){
            this.diff = diff;
            this.row = row;
            this.col = col;
        }

    }
}