// Last updated: 1/1/2027, 7:53:45 PM
class Solution {
    public int minPatches(int[] nums, int n) {
        int patches = 0;
        long maxReach = 0;
        int i = 0;
        while(maxReach<n){
            if(i<nums.length && nums[i]<=maxReach+1){
                maxReach+=nums[i];
                i++;
            }
            else{
                maxReach+=(maxReach+1);
                patches++;
            }
        }

        return patches;
    }
}