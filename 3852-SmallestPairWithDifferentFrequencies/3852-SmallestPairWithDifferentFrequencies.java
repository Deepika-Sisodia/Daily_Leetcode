// Last updated: 12/28/2026, 3:12:13 PM
class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        
        int[] ans = {-1,-1};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        
        List<Integer> ll = new ArrayList<>(map.keySet());
        Collections.sort(ll);

        for(int i=0; i<ll.size(); i++){
            for(int j=i+1; j<ll.size(); j++){
                if(!map.get(ll.get(i)).equals(map.get(ll.get(j)))){
                    ans[0] = ll.get(i);
                    ans[1] = ll.get(j);
                    return ans;
                }
            }
        }
        
        return ans;
    }
}