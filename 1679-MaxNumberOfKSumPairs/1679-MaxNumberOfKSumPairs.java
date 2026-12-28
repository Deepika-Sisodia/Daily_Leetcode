// Last updated: 12/28/2026, 3:20:52 PM
class Solution {
    public int maxOperations(int[] nums, int k) {
        int n = nums.length;

        Arrays.sort(nums);
        
        int i=0, j=n-1, c=0;

        while(i<j){
            int sum = nums[i]+nums[j];

            if(sum == k){
                i++;
                j--;
                c++;
            }
            else{
                if(sum>k){
                    j--;
                }
                else{
                    i++;
                }
            }
        }

        return c;
    }
}