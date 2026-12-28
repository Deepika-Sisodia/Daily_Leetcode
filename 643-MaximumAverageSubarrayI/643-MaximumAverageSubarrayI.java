// Last updated: 12/28/2026, 3:31:10 PM
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double ans = -1e9;
        for(int i=0; i<=nums.length-k; i++){
            int avg = 0;
            int sum = 0;
            for(int j=i; j<i+k; j++){
                sum += nums[j];
            }
            ans = Math.max((double) sum/k, ans);
        }

        return ans;
    }
}