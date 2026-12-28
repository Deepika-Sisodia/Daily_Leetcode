// Last updated: 12/28/2026, 3:27:28 PM
class Solution {
    Integer[][] dp;
    public int minFlipsMonoIncr(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        dp = new Integer[n+1][2];
        int keep = solve(arr, 1, arr[0] - '0');
        int flip = 1 + solve(arr, 1, (arr[0] == '0') ? 1 : 0);
        return Math.min(keep,flip);
    }
    public int solve(char[] s, int idx, int prev){
        if(idx>=s.length){
            return 0;
        }
        if(dp[idx][prev] != null) return dp[idx][prev];
        int flip = Integer.MAX_VALUE;
        int not_flip = Integer.MAX_VALUE;
        if(s[idx]=='0'){
            if(prev == 0){
                flip = 1 + solve(s,idx+1,1);
                not_flip = solve(s,idx+1,0);
            }
            else{
                flip = 1 + solve(s,idx+1,1);
            }

        }
        else{
            if(prev == 0){
                flip = 1 + solve(s,idx+1,0);
                not_flip = solve(s,idx+1,1);
            }
            else{
                not_flip = solve(s,idx+1,1);
            }
        }

        return dp[idx][prev] = Math.min(flip,not_flip);
    }
}