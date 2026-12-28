// Last updated: 12/28/2026, 3:12:44 PM
class Solution {
    public int minMoves(int[] nums) {
        int n = nums.length;
        int max = 0;

        for(int i=0; i<n; i++){
            max = Math.max(nums[i], max);
        }

        int moves = 0;

        for(int i=0; i<n; i++){
            moves += (max-nums[i]);
        }

        return moves;
    }
}