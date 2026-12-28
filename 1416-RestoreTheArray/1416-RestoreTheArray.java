// Last updated: 12/28/2026, 3:22:41 PM
class Solution {
    Integer[] dp;
    int mod = 1_000_000_007;
    public int numberOfArrays(String s, int k) {
        dp = new Integer[s.length()+1];
        return solve(s,k,0);
    }

    public int solve(String s, int k, int start){
        if(start>=s.length()){
            return 1;
        }
        if(s.charAt(start)=='0'){
            return 0;
        }

        if(dp[start] != null){
            return dp[start];
        }

        int ways = 0;
        long val = 0;
        for(int end = start; end<s.length(); end++){
            val = val*10 + (s.charAt(end)-'0');
            if(val>k) break;

            ways = (ways + solve(s, k, end+1)) % mod;
        }

        return dp[start] = ways;
    }
}