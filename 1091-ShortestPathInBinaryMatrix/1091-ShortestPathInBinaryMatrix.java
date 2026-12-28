// Last updated: 12/28/2026, 3:25:28 PM
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1},{1,1},{-1,1},{1,-1},{-1,-1}};

        if(grid[0][0]==1 || grid[n-1][m-1]==1){
            return -1;
        }
        int level = 0;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0,0});
        grid[0][0] = 1;

        while(!q.isEmpty()){
            int len = q.size();
            level++;
            while(len-->0){
                int[] curr = q.remove();
                
                int x = curr[0];
                int y = curr[1];

                if(x==n-1 && y==m-1){
                    return level;
                }

                for(int[] d:dir){
                    int newX = x+d[0];
                    int newY = y+d[1];
                    if(newX>=0 && newY>=0 && newX<n && newY<m && grid[newX][newY]==0){
                        q.add(new int[] {newX,newY});
                        grid[newX][newY] = 1;
                    }
                }
            }
        }

        return -1;
        
    }
} 