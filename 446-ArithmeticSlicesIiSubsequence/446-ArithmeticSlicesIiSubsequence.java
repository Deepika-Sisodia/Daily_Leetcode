// Last updated: 1/1/2027, 7:51:30 PM
class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        HashMap<Long,Integer>[] map = new HashMap[n];

        for(int i=0; i<n; i++){
            map[i] = new HashMap<>();
        }

        int ans = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                long diff = (long) nums[i] - nums[j];
                int counti = map[i].getOrDefault(diff,0);
                int countj = map[j].getOrDefault(diff,0);
                ans += countj;

                map[i].put(diff, counti + countj + 1);
            }
        }
        
        return ans;
    }
}