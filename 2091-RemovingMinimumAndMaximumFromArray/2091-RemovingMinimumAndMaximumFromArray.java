// Last updated: 12/28/2026, 3:18:41 PM
class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        int minIdx=0;
        int maxIdx=0;
        for(int i=1; i<n; i++){
            if(nums[i]>nums[maxIdx]){
                maxIdx = i;
            }

            if(nums[i]<nums[minIdx]){
                minIdx = i;
            }
        }

        int i = Math.min(minIdx,maxIdx);

        int j = Math.max(minIdx,maxIdx);

        int left = j+1;
        int right = n-i;

        int both = (i+1)+(n-j);

        return Math.min(both, Math.min(left,right));

    }
}