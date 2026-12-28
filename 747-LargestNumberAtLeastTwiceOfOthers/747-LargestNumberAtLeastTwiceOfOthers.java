// Last updated: 12/28/2026, 3:29:43 PM
class Solution {
    public int dominantIndex(int[] nums) {
        int max = 0, idx=0;
        for(int i=0; i<nums.length; i++){
            if(max<nums[i]){
                max = nums[i];
                idx = i;
            }
        }

        for(int i=0; i<nums.length; i++){
            if(max!=nums[i] && max<2*nums[i]){
                return -1;
            }
        }
        return idx;
    }
}