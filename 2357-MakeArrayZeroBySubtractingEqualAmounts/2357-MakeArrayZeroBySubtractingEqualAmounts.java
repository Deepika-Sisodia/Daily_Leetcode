// Last updated: 12/28/2026, 3:17:21 PM
class Solution {
    public int minimumOperations(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i: nums){
            if(i>0){
                set.add(i);
            }
        }
        return set.size();
    }
}