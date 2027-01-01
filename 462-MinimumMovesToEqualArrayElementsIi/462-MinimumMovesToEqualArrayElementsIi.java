// Last updated: 1/1/2027, 7:50:56 PM
class Solution {
    public int minMoves2(int[] nums) {
        int n = nums.length;
        
        Arrays.sort(nums);

        int val = nums[n/2];

        int ans = 0;

        for(int i=0; i<n; i++){
            ans += Math.abs(nums[i]-val);
        }

        return ans;
    }
}