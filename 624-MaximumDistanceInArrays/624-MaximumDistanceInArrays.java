// Last updated: 12/28/2026, 3:31:24 PM
class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int min = arrays.get(0).get(0);
        int max = arrays.get(0).get(arrays.get(0).size()-1);
        int ans = 0;

        for(int i=1; i<arrays.size(); i++){
            List<Integer> curr = arrays.get(i);
            int currMin = curr.get(0);
            int currMax = curr.get(curr.size()-1);

            ans = Math.max(ans, Math.abs(max-currMin));
            ans = Math.max(ans, Math.abs(currMax-min));

            min = Math.min(currMin,min);
            max = Math.max(currMax,max);
        }

        return ans;
    }
}