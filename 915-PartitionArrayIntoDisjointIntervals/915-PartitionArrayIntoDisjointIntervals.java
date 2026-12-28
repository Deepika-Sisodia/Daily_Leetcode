// Last updated: 12/28/2026, 3:27:46 PM
class Solution {
    public int partitionDisjoint(int[] nums) {
        int n = nums.length;
        int[] minSuff = new int[n];
        minSuff[n-1] = nums[n-1];
        for(int i=n-2; i>=0; i--){
            minSuff[i] = Math.min(minSuff[i+1],nums[i]);
        }

        int maxLeft = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            maxLeft = Math.max(maxLeft,nums[i]);

            if(maxLeft<=minSuff[i+1]){
                return i+1;
            }
        }

        return 0;
    }
}