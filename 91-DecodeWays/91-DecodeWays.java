// Last updated: 1/1/2027, 8:00:56 PM
class Solution {
    public int numDecodings(String s) {
        Integer[] dp = new Integer[s.length()];
        return decode(s,0,dp);
    }
    public int decode(String s, int idx, Integer[] dp){
        if(idx==s.length()){
            return 1;
        }

        if(s.charAt(idx)=='0'){
            return 0;
        }

        if(dp[idx]!=null){
            return dp[idx];
        }

        int ways = 0;

        ways += decode(s,idx+1,dp);

        if(idx+1<s.length()){
            int val = Integer.parseInt(s.substring(idx,idx+2));
            if(val>=10 && val<=26){
                ways+=decode(s,idx+2,dp);
            }
        }

        return dp[idx] = ways;
    }
}