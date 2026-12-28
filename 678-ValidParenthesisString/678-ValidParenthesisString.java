// Last updated: 12/28/2026, 3:30:38 PM
class Solution {
    Boolean[][] dp;
    public boolean checkValidString(String s) {
        int n = s.length();
        dp = new Boolean[n][n+1];
        return func(s,0,0);
    }

    public boolean func(String s, int idx, int cnt){
        if(cnt<0){
            return false;
        }

        if(idx==s.length()){
            return cnt==0;
        }

        if(dp[idx][cnt] != null){
            return dp[idx][cnt];
        }

        boolean ans;

        if(s.charAt(idx) == '('){
            ans = func(s,idx+1,cnt+1);
        }

        else if(s.charAt(idx) == ')'){
            ans = func(s,idx+1,cnt-1);
        }

        else{
            ans = func(s,idx+1,cnt+1) || func(s,idx+1,cnt-1) || func(s,idx+1,cnt);
        }

        return dp[idx][cnt] = ans;
    }
}