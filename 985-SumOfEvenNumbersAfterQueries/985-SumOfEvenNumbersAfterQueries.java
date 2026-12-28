// Last updated: 12/28/2026, 3:26:39 PM
class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int[] ans = new int[queries.length];
        for(int i=0; i<queries.length; i++){
            int idx = queries[i][1];
            int val = queries[i][0];
            nums[idx] = nums[idx] + val; 
            int sum = 0;
            for(int j=0; j<nums.length; j++){
                if(nums[j]%2==0){
                    sum += nums[j];
                }
            }
            ans[i] = sum;
        }

        return ans;
    }
}