// Last updated: 12/28/2026, 3:23:30 PM
class Solution {
    public int minInsertions(String s) {
        StringBuilder sb = new StringBuilder(s);
        String rev = sb.reverse().toString();

        return s.length() - LCS(s,rev);
    }

    public int LCS(String s1, String s2){
        // int m = s1.length();
        // int n = s2.length();
        // int[][] dp = new int[m+1][n+1];

        // for(int i=1; i<=m; i++){
        //     for(int j=1; j<=n; j++){
        //         if(s1.charAt(i-1)==s2.charAt(j-1)){
        //             dp[i][j] = 1 + dp[i-1][j-1];
        //         }
        //         else{
        //             dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
        //         }
        //     }
        // }

        // return dp[m][n];

        int[][] dp = new int[s1.length()][s2.length()];
        for(int[] i: dp){
            Arrays.fill(i,-1);
        }

        return func(s1,s2,0,0,dp);
    }

    public static int func(String s1, String s2, int i, int j, int[][] dp){
        if(i>=s1.length() || j>=s2.length()){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        if(s1.charAt(i) == s2.charAt(j)){
            return dp[i][j] = 1 + func(s1,s2,i+1,j+1,dp);
        }
        else{
            return dp[i][j] = Math.max(func(s1,s2,i+1,j,dp), func(s1,s2,i,j+1,dp));
        }

    }
}