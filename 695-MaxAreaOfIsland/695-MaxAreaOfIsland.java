// Last updated: 12/28/2026, 3:30:29 PM
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int max = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                int area = dfs(grid,i,j);
                max = Math.max(max,area);
            }
        }
        return max;
    }

    public int dfs(int[][] grid, int row, int col){
        if(row<0 || col<0 || row>=grid.length || col >=grid[0].length || grid[row][col]==0){
            return 0;
        }

        int steps = 0;

        grid[row][col] = 0;
        steps++;

        int up = dfs(grid,row-1,col);
        int down = dfs(grid,row+1,col);
        int right = dfs(grid,row,col-1);
        int left = dfs(grid,row,col+1);

        return 1 + up + down + right + left;
    }
}