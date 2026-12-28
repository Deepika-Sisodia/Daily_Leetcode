// Last updated: 12/28/2026, 3:27:21 PM
class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];
        for(int i=0; i<n; i++){
            dp[0][i] = matrix[0][i];
        }

        for(int i=1; i<m; i++){
            for(int j=0; j<n; j++){
                if(j==0){
                    int c = dp[i-1][j];
                    int rd = dp[i-1][j+1];
                    dp[i][j] = matrix[i][j] + Math.min(c,rd);
                }
                else if(j==n-1){
                    int ld = dp[i-1][j-1];
                    int c = dp[i-1][j];
                    dp[i][j] = matrix[i][j] + Math.min(c,ld);
                }
                else{
                    int ld = dp[i-1][j-1];
                    int c = dp[i-1][j];
                    int rd = dp[i-1][j+1];

                    dp[i][j] = matrix[i][j] + Math.min(c,Math.min(ld,rd));
                }
            }
        }
        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            min = Math.min(dp[m-1][i],min);
        }

        return min;
    }
}