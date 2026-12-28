// Last updated: 12/28/2026, 3:26:34 PM
class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return subarrayLessThanK(nums,k)-subarrayLessThanK(nums,k-1);
    }

    public int subarrayLessThanK(int[] nums, int k){
        if(k==0) return 0;
        int n = nums.length;
        int l = 0, r = 0, cnt = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        while(r<n){
            map.put(nums[r], map.getOrDefault(nums[r],0)+1);

            while(map.size()>k){
                map.put(nums[l], map.get(nums[l])-1);

                if(map.get(nums[l])==0){
                    map.remove(nums[l]);
                }
                l++;
            }
            
            cnt = cnt + (r-l+1);
            r++;
        }

        return cnt;
    }
}