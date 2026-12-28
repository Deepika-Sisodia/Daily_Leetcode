// Last updated: 12/28/2026, 3:32:26 PM
class Solution {
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        int[][][] dp = new int[n][n][n];

        return remove(boxes,0,n-1,0,dp);
    }

    public int remove(int[] boxes, int l, int r, int k, int[][][] dp){
        if(l>r) return 0;

        while(l+1<=r && boxes[l]==boxes[l+1]){
            l++;
            k++;
        }

        if(dp[l][r][k]!=0) return dp[l][r][k];


        int res = (k+1)*(k+1) + remove(boxes,l+1,r,0,dp);

        for(int m=l+1; m<=r; m++){
            if(boxes[l]==boxes[m] && boxes[m]!=boxes[m-1]){
                res = Math.max(res, remove(boxes,l+1,m-1,0,dp) + remove(boxes,m,r,k+1,dp));
            }
        }

        dp[l][r][k] = res;

        return res;
    }
}