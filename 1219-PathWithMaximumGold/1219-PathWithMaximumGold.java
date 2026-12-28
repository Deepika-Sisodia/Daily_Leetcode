// Last updated: 12/28/2026, 3:24:29 PM
class Solution {
    public int getMaximumGold(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int max = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]!=0){
                    int val = func(grid,i,j,m,n);
                    max = Math.max(max,val);
                }
            }
        }

        return max;
    }

    public int func(int[][] grid, int i, int j, int m, int n){
        if(i>=m || i<0 || j>=n || j<0 || grid[i][j]==0){
            return 0;
        }

        int val = grid[i][j];
        grid[i][j] = 0;

        int up = val + func(grid,i-1,j,m,n);
        int down = val + func(grid,i+1,j,m,n);
        int left = val + func(grid,i,j-1,m,n);
        int right = val + func(grid,i,j+1,m,n);

        grid[i][j] = val;

        return Math.max(up, Math.max(down, Math.max(left,right)));
    }
}