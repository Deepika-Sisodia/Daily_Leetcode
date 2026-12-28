// Last updated: 12/28/2026, 3:30:57 PM
class Solution {
    public boolean isPossible(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        HashMap<Integer, Integer> need = new HashMap<>();

        for(int key: nums){
            if(map.get(key)==0) continue;

            if(need.getOrDefault(key,0)>0){
                need.put(key, need.get(key)-1);
                need.put(key+1, need.getOrDefault(key+1, 0) + 1);
            }
            else if(map.getOrDefault(key+1,0)>0 && map.getOrDefault(key+2,0)>0){
                map.put(key+1, map.get(key+1)-1);
                map.put(key+2, map.get(key+2)-1);
                need.put(key+3, need.getOrDefault(key+3,0)+1);
            }

            else{
                return false;
            }

            map.put(key, map.get(key)-1);
        }

        return true;
    }
}