// Last updated: 12/28/2026, 3:20:35 PM
class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;

        int[][] dp = new int[m][n];
        for(int[] i : dp){
            Arrays.fill(i,-1);
        }

        Queue<int[]> q = new LinkedList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(isWater[i][j] == 1){
                    dp[i][j] = 0;
                    q.add(new int[] {i,j});
                }
            }
        }

        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];

            for(int i=0; i<dir.length; i++){
                int r = row + dir[i][0];
                int c = col + dir[i][1];

                if(r>=0 && r<m && c>=0 && c<n && dp[r][c] == -1){
                    dp[r][c] = dp[row][col] + 1;
                    q.add(new int[]{r,c});
                }
            }
        }

        return dp;
    }
}