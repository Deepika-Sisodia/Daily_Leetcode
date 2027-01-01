// Last updated: 1/1/2027, 7:53:18 PM
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        ArrayList<Map.Entry<Integer,Integer>> ll = new ArrayList<>(map.entrySet());
        Collections.sort(ll, (a,b)-> b.getValue()-a.getValue());
        
        int[] ans = new int[k];
        int i=0;
        for(Map.Entry<Integer, Integer> entry : ll){
            if(k>0){
                ans[i] = entry.getKey();
                i++;
                k--;
            }
        }

        return ans;
    }
}