// Last updated: 1/1/2027, 7:55:19 PM
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        
        int max = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){
            if(i%k==0) max = Integer.MIN_VALUE;

            max = Math.max(max, nums[i]);
            prefix[i] = max;
        }

        for(int i=n-1; i>=0; i--){
            if(i%k==0) max = Integer.MIN_VALUE;

            max = Math.max(max, nums[i]);
            suffix[i] = max;
        }

        int[] ans = new int[n-k+1];

        for(int i=0; i<=n-k; i++){
            ans[i] = Math.max(suffix[i], prefix[i+k-1]);
        }
        

        return ans;
    }
}