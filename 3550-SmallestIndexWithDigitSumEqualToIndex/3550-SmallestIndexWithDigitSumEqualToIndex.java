// Last updated: 12/28/2026, 3:13:39 PM
class Solution {
    public int smallestIndex(int[] nums) {
        int n = nums.length;

        for(int i=0; i<n; i++){
            int val = nums[i];
            int s = 0;
            while(val>0){
                int rem = val % 10;
                s += rem;
                val /= 10;
            }

            if(s==i){
                return i;
            }
        }

        return -1;
    }
}