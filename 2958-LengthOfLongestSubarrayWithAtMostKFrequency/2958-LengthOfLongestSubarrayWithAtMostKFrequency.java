// Last updated: 12/28/2026, 3:15:41 PM
class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        
        int n = nums.length;

        int l=0,r=0;
        int max = 0;

        while(r<n){
            map.put(nums[r], map.getOrDefault(nums[r], 0)+1);
            
            while(map.get(nums[r])>k){
                map.put(nums[l], map.get(nums[l])-1);
                if(map.get(nums[l])==0){
                    map.remove(nums[l]);
                }
                l++;
            }

            max = Math.max(r-l+1,max);
            r++;
        }

        return max;


    }
}