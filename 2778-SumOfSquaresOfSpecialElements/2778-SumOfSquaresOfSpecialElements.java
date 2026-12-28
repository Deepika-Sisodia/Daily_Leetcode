// Last updated: 12/28/2026, 3:16:09 PM
class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for(int i=1; i<=n; i++){
            if(n%i==0){
                sum += nums[i-1]*nums[i-1];
            }
        }

        return sum;
    }
}