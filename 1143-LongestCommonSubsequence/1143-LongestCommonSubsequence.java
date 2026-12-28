// Last updated: 12/28/2026, 3:25:02 PM
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
    //     int[][] dp = new int[text1.length()][text2.length()];
    //     for(int[] i: dp){
    //         Arrays.fill(i,-1);
    //     }
    //     return LCS(text1,text2,0,0,dp);
    // }

    // public int LCS(String s1, String s2, int i, int j, int[][] dp){
    //     if(i==s1.length() || j==s2.length()){
    //         return 0;
    //     }

    //     int ways = 0;

    //     if(dp[i][j]!=-1){
    //         return dp[i][j];
    //     }

    //     if(s1.charAt(i)==s2.charAt(j)){
    //         ways = 1 + LCS(s1,s2,i+1,j+1,dp);
    //     }
    //     else{
    //         int f = LCS(s1,s2,i,j+1,dp);
    //         int s = LCS(s1,s2,i+1,j,dp);

    //         ways = Math.max(f,s);
    //     }

    //     return dp[i][j] = ways;
    // }

    int m = text1.length();
    int n = text2.length();

    int[][] dp = new int[m+1][n+1];

    for(int i=1; i<=m; i++){
        for(int j=1; j<=n; j++){
            if(text1.charAt(i-1)==text2.charAt(j-1)){
                dp[i][j] = dp[i-1][j-1]+1;
            }
            else{
                dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }
    }

        return dp[m][n];
    }
}