// Last updated: 12/28/2026, 3:17:47 PM
class Solution {
    public int totalSteps(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Stack<Integer> st = new Stack<>();
        int ans = 0;

        for(int i=n-1; i>=0; i--){
            int maxSteps = 0;
            while(!st.isEmpty() && nums[i]>nums[st.peek()]){
                maxSteps = Math.max(maxSteps+1, dp[st.peek()]);
                st.pop();
            }
            dp[i] = maxSteps;
            ans = Math.max(ans,dp[i]);
            st.push(i);
        }

        return ans;
    }
}