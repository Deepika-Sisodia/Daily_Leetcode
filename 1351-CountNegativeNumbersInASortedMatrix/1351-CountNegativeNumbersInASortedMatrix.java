// Last updated: 12/28/2026, 3:22:57 PM
class Solution {
    public int countNegatives(int[][] grid) {
        int count=0;
        int row=0;
        int col=grid[0].length-1;
        while(row<grid.length && col>=0){
            if(grid[row][col]<0){
                count=count+(grid.length-row);
                col--;
            }
            else{
                row++;
            }
        }
        return count;
        
    }
}