// Last updated: 1/1/2027, 8:02:03 PM
class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];

        int sr = 0;
        for(int i=0; i<m; i++){
            sr+=grid[i][0];
            dp[i][0] = sr;
        }
        int sc  = 0;
        for(int i=0; i<n; i++){
            sc+=grid[0][i];
            dp[0][i] = sc;
        }

        for(int i=1; i<m; i++){
            for(int j=1; j<n; j++){
                dp[i][j] = grid[i][j] + Math.min(dp[i-1][j], dp[i][j-1]);
            }
        }

        return dp[m-1][n-1];
    }
}