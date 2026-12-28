// Last updated: 12/28/2026, 3:13:00 PM
class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        int count = 0;

        for(int i=0; i<n; i++){
            int tcount = 0;
            for(int j=i; j<n; j++){
                if(nums[j]==target){
                    tcount++;
                }

                int len = j-i+1;
                if(tcount>len/2){
                    count++;
                }
            }
        }

        return count;
    }
}