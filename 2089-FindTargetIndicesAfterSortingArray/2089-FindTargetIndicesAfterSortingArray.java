// Last updated: 12/28/2026, 3:18:46 PM
class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> ll = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            if(nums[i]==target){
                ll.add(i);
            }
        }
        return ll;
    }
}