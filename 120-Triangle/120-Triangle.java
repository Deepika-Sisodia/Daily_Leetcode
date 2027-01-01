// Last updated: 1/1/2027, 7:59:39 PM
class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];

        for(int i=0; i<triangle.get(n-1).size(); i++){
            dp[n-1][i] = triangle.get(n-1).get(i);
        }

        for(int i=n-2; i>=0; i--){
            for(int j=0; j<triangle.get(i).size(); j++){
                int up = dp[i+1][j];
                int udg = dp[i+1][j+1];

                dp[i][j] = triangle.get(i).get(j) + Math.min(up,udg);
            }
        }

        return dp[0][0];
    }
}