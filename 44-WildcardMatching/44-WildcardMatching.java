// Last updated: 1/1/2027, 8:03:00 PM
class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        Boolean[][] dp = new Boolean[m][n];

        return matching(s,p,m-1,n-1,dp); 
    }

    public boolean matching(String s, String p, int i, int j, Boolean[][] dp){
        if(i<0 && j<0) return true;

        if(i>=0 && j<0) return false;

        if(i<0 && j>=0){
            for(int ii=0; ii<=j; ii++){
                if(p.charAt(ii)!='*'){
                    return false;
                }
            }

            return true;
        }

        if(dp[i][j]!=null){
            return dp[i][j];
        }

        if(s.charAt(i)==p.charAt(j) || p.charAt(j)=='?'){
            return dp[i][j] = matching(s,p,i-1,j-1,dp);
        }
        if(p.charAt(j)=='*'){
            return dp[i][j] = matching(s,p,i-1,j,dp) || matching(s,p,i,j-1,dp);
        }

        return dp[i][j] = false;
    }
}