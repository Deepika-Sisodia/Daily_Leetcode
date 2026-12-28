// Last updated: 12/28/2026, 3:12:49 PM
class Solution {
    public int missingMultiple(int[] nums, int k) {
        int n = nums.length;

        Set<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            set.add(nums[i]);
        }


        int val = k;

        while(set.contains(val)){

            val += k;
        }

        return val;
    }
}