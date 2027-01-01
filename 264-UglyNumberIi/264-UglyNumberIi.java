// Last updated: 1/1/2027, 7:55:00 PM
class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n+1];
        int i2 = 1;
        int i3 = 1;
        int i5 = 1;
        dp[1] = 1;
        for(int i=2; i<=n; i++){
            int num2 = dp[i2]*2;
            int num3 = dp[i3]*3;
            int num5 = dp[i5]*5;

            int ans = Math.min(num2, Math.min(num3,num5));

            dp[i] = ans;

            if(ans == num2){
                i2++;
            }
            if(ans == num3){
                i3++;
            }
            if(ans == num5){
                i5++;
            }
        }
        return dp[n];
    }
}