// Last updated: 12/28/2026, 3:30:12 PM
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color){
            return image;
        }

        dfs(image,sr,sc,image[sr][sc],color);
        return image;
    }

    public void dfs(int[][] grid, int r, int c, int curr, int target){
        if(r>=grid.length || r<0 || c>=grid[0].length || c<0 || grid[r][c] != curr){
            return;
        }

        grid[r][c] = target;

        dfs(grid,r+1,c,curr,target);
        dfs(grid,r-1,c,curr,target);
        dfs(grid,r,c+1,curr,target);
        dfs(grid,r,c-1,curr,target);
    }
}