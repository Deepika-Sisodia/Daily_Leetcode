// Last updated: 12/28/2026, 3:27:16 PM
class Solution {
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int m=0;
        for(int i=1; i<nums.length; i++){
            if(nums[i-1]>=nums[i]){
                m+=nums[i-1]-nums[i]+1;
                nums[i]=nums[i-1]+1;
            }
        }
        return m;
        
    }
}