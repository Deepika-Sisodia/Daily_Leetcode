// Last updated: 1/1/2027, 8:04:38 PM
class Solution {
    Boolean[][] dp;
    public boolean isMatch(String s, String p) {
        dp = new Boolean[s.length()+1][p.length()+1];
        return solve(s,p,0,0);
    }

    public boolean solve(String s, String p, int i, int j){
        if(dp[i][j]!=null){
            return dp[i][j];
        }

        if(p.length()==j){
            return dp[i][j] = s.length()==i;
        }

        boolean matched = false;

        if((s.length() > i) && (s.charAt(i)==p.charAt(j) || p.charAt(j)=='.')){
            matched = true;
        }

        if(p.length()>j+1 && p.charAt(j+1)=='*'){
            boolean not_take = solve(s,p,i,j+2);
            boolean take = matched && solve(s,p,i+1,j);

            return dp[i][j] = not_take || take;
        }

        return dp[i][j] = matched && solve(s,p,i+1,j+1);

    }
}