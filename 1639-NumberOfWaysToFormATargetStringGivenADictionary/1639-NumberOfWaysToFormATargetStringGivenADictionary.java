// Last updated: 12/28/2026, 3:21:16 PM
class Solution {
    Long[][] dp;
    int mod = 1_000_000_007;
    public int numWays(String[] words, String target) {

        int m = words.length;
        int k = words[0].length();
        int[][] freq = new int[26][k];

        for(String word : words){
            for(int j=0; j<k; j++){
                char ch = word.charAt(j);
                freq[ch-'a'][j]++;
            }
        }
        
        dp = new Long[target.length()][k];

        return (int) solve(freq,0,0,k,target);
    }

    public long solve(int[][] freq, int i, int j, int k, String target){
        if(i==target.length()){
            return 1;
        }
        if(j==k){
            return 0;
        }

        if(dp[i][j] != null) return dp[i][j];

        long not_taken = solve(freq,i,j+1,k,target);
        long taken = (long) freq[target.charAt(i)-'a'][j]*solve(freq,i+1,j+1,k,target);

        return (dp[i][j] = not_taken + taken) % mod;
    }
}