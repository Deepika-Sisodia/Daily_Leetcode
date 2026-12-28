// Last updated: 12/28/2026, 3:14:47 PM
class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        for(int i=0; i<=nums.length-3; i++){
            int first = nums[i];
            int middle = nums[i+1];
            int last = nums[i+2];
            if(middle%2==0){
                if(first+last==middle/2){
                    count++;
                }
            }
        }
        return count;
    }
}