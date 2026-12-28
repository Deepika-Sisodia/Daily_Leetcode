// Last updated: 12/28/2026, 3:13:02 PM
class Solution {
    public int longestBalanced(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for(int i=0; i<n; i++){
            HashSet<Integer> marked = new HashSet<>();
            int[] count = new int[2];
            for(int j=i; j<n; j++){
                if(marked.add(nums[j])){
                    count[nums[j]%2]++;
                }

                if(count[0]==count[1]){
                    ans = Math.max(ans, j-i+1);
                }
            }
        }

        return ans;
    }
}