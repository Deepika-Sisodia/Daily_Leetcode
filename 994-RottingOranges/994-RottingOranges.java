// Last updated: 12/28/2026, 3:26:26 PM
class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int fresh = 0;
        Queue<int[]> q = new LinkedList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==2){
                    q.offer(new int[] {i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0) return 0;
        int time = 0;

        while(!q.isEmpty()){
            int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
            int l = q.size();

            while(l-->0){
                int[] curr = q.poll();
                int row = curr[0];
                int col = curr[1];

                for(int i=0; i<dir.length; i++){
                    int r = row + dir[i][0];
                    int c = col + dir[i][1];

                    if(r>=0 && r<m && c>=0 && c<n && grid[r][c]==1){
                        grid[r][c] = 2;
                        fresh--;
                        q.offer(new int[] {r,c});
                    }
                }
            }

            time++;

        }

        if(fresh!=0) return -1;

        return time-1;
    }
}