// Last updated: 12/28/2026, 3:23:54 PM
class Solution {
    Integer[][] dp;
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        dp = new Integer[piles.size()][k+1];
        return solve(piles,0,k);
    }
    public int solve(List<List<Integer>> arr, int i, int k){
        if(i>=arr.size()){
            return 0;
        }

        if(dp[i][k] != null){
            return dp[i][k];
        }

        int not_taken = solve(arr,i+1,k);
        int taken = 0, sum = 0;

        for(int j=0; j<Math.min(k,arr.get(i).size()); j++){
            sum += arr.get(i).get(j);
            int money = sum + solve(arr,i+1,k-(j+1));
            taken = Math.max(taken, money);
        }

        return dp[i][k] = Math.max(not_taken,taken);
    }
}