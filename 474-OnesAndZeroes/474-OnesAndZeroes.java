// Last updated: 1/1/2027, 7:50:50 PM
class Solution {
    //Integer[][][] dp;
    public int findMaxForm(String[] strs, int m, int n) {
        //dp = new Integer[strs.length][m+1][n+1];
        //return func(strs,n,m,0);
        int l = strs.length;
        int[][] dp = new int[m+1][n+1];

        for(int i=0; i<l; i++){
            int ones = 0, zeroes = 0;

            for(int j=0; j<strs[i].length(); j++){
                if(strs[i].charAt(j)=='0'){
                    zeroes++;
                }
                else{
                    ones++;
                }
            }

            for(int j=m; j>=zeroes; j--){
                for(int k=n; k>=ones; k--){
                    dp[j][k] = Math.max(dp[j][k], 1 + dp[j-zeroes][k-ones]);
                }
            }
        }

        return dp[m][n];
    }
    // public int func(String[] strs, int n, int m, int idx){
    //     if(idx==strs.length){
    //         return 0;
    //     }

    //     if(dp[idx][m][n] != null){
    //         return dp[idx][m][n];
    //     }
    //     int ones = 0;
    //     int zeroes = 0;

    //     for(int i=0; i<strs[idx].length(); i++){
    //         if(strs[idx].charAt(i) == '0'){
    //             zeroes++;
    //         }
    //         else{
    //             ones++;
    //         }
    //     }

    //     int not_take = func(strs,n,m,idx+1);
    //     int take = 0;

    //     if(zeroes<=m && ones<=n){
    //         take = 1 + func(strs,n-ones,m-zeroes,idx+1);
    //     }

    //     return dp[idx][m][n] = Math.max(take,not_take);
    // }
}