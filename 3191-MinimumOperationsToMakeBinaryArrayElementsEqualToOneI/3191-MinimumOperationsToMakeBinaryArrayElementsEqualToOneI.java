// Last updated: 12/28/2026, 3:15:13 PM
class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int c = 0;
        for(int i=0; i<n; i++){
            if(nums[i]==0 && i+2>=n){
                return -1;
            }
            else if(nums[i]==0 && i+2<n){
                nums[i]=1;
                nums[i+1] = nums[i+1]==0 ? 1:0;
                nums[i+2] = nums[i+2]==0 ? 1:0;
                c++;
            }
        }

        return c;
    }
}