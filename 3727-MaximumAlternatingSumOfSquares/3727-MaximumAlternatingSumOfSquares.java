// Last updated: 12/28/2026, 3:12:52 PM
class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;

        for(int i=0; i<nums.length; i++){
            if(nums[i]<0){
                nums[i] = Math.abs(nums[i]);
            }
        }

        Arrays.sort(nums);
        int i=0, j=n-1;
        long sum = 0;

        while(i<j){
            sum += (long) nums[j]*nums[j];
            sum -= (long) nums[i]*nums[i];
            i++;
            j--;
        }

        if(i==j){
            sum += (long) nums[i]*nums[i];
        }

        return sum;
    }
}