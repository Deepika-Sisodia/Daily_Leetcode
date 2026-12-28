// Last updated: 12/28/2026, 3:19:42 PM
class Solution {
    public int maxProductDifference(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        return (nums[n-1]*nums[n-2])-(nums[0]*nums[1]);
    }
}