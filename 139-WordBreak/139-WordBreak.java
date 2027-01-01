// Last updated: 1/1/2027, 7:58:45 PM
class Solution {
    Boolean[] dp;
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        dp = new Boolean[n+1];
        return func(s,wordDict,0);
    }

    public boolean func(String s, List<String> list, int idx){
        if(idx == s.length()){
            return true;
        }
        if(dp[idx] != null){
            return dp[idx];
        }

        for(int i=idx; i<s.length(); i++){
            String part = s.substring(idx,i+1);

            if(list.contains(part) && func(s,list,i+1)){
                return dp[idx] = true;
            }
        }

        return dp[idx] = false;
    }
}