// Last updated: 12/28/2026, 3:20:46 PM
class Solution {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        Deque<Integer> dq = new ArrayDeque<>();

        dp[0] = nums[0];
        dq.addLast(0);

        for(int i=1; i<n; i++){
            // removing out of window indexes
            while(!dq.isEmpty() && dq.peekFirst() < i-k){
                dq.pollFirst();
            }
            // best previous values
            dp[i] = nums[i] + dp[dq.peekFirst()];
            // maintaining decreasing order
            while(!dq.isEmpty() && dp[dq.peekLast()]<=dp[i]){
                dq.pollLast();
            }

            dq.addLast(i);
        }

        return dp[n-1];
    }
}