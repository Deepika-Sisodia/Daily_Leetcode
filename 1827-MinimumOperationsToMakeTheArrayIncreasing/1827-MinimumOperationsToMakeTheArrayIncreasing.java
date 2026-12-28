// Last updated: 12/28/2026, 3:20:06 PM
class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int steps = 0;

        for(int i=1; i<n; i++){
            if(nums[i]<=nums[i-1]){
                steps += nums[i-1]-nums[i] + 1;
                nums[i] += nums[i-1] - nums[i] + 1;
            }
        }

        return steps;
    }
}