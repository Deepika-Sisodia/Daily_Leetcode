// Last updated: 12/28/2026, 3:31:45 PM
class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;

        int right = -1;
        for(int i=0; i<n; i++){
            if(max<=nums[i]){
                max = nums[i];
            }
            else{
                right = i;
            }
        }

        int min = Integer.MAX_VALUE;
        int left = -1;

        for(int i=n-1; i>=0; i--){
            if(min>=nums[i]){
                min = nums[i];
            }
            else{
                left = i;
            }
        }

        if(right == -1) return 0;
        return right - left + 1;
    }
}