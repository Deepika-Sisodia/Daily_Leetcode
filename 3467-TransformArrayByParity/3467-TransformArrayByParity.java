// Last updated: 12/28/2026, 3:14:13 PM
class Solution {
    public int[] transformArray(int[] nums) {
        for(int i=0; i<nums.length; i++){
            if(nums[i]%2==0){
                nums[i]=0;
            }
            else{
                nums[i]=1;
            }
        }

        Arrays.sort(nums);
        return nums;
        
    }
}