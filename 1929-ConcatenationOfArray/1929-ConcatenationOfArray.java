// Last updated: 12/28/2026, 3:19:30 PM
class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] arr = new int[2*nums.length];
        for(int i=0; i<nums.length; i++){
            arr[i]=nums[i];

        }
        for(int i=nums.length; i<arr.length; i++){
            arr[i]=nums[i-nums.length];
        }

        return arr;
        
    }
}