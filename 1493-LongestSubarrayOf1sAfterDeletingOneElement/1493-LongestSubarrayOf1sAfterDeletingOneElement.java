// Last updated: 12/28/2026, 3:21:52 PM
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int l=0;
        int max = 0;
        int zeros = 0;

        for(int i=0; i<n; i++){
            if(nums[i]==0) zeros++;

            while(zeros>1){
                if(nums[l]==0) zeros--;
                l++;
            }

            max = Math.max(max, i-l);
        }

        return max;
    }
}