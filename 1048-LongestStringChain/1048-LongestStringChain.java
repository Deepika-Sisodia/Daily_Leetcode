// Last updated: 12/28/2026, 3:25:48 PM
class Solution {
    public int longestStrChain(String[] words) {
        Arrays.sort(words, (a,b)-> a.length()-b.length());
        int n = words.length;
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        int maxi = 1;

        for(int i=1; i<n; i++){
            for(int j=0; j<i; j++){
                if(compare(words[i],words[j]) && dp[i] < 1 + dp[j]){
                    dp[i] = 1 + dp[j];
                }

                maxi = Math.max(maxi,dp[i]);
            }
        }

        return maxi;
    }

    public boolean compare(String s1, String s2){
        int i=0, j=0;
        if(s1.length() != s2.length()+1) return false;

        while(i<s1.length() && j<s2.length()){
            if(s1.charAt(i)==s2.charAt(j)){
                i++;
                j++;
            }
            else{
                i++;
            }
        }

        return j>=s2.length();
    }
}