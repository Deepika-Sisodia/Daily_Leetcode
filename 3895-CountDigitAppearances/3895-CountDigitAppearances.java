// Last updated: 12/28/2026, 3:11:36 PM
class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int n = nums.length;
        int c = 0;
        
        for(int i=0; i<n; i++){
            int num = nums[i];
            while(num>0){
                int rem = num % 10;
                if(rem == digit){
                    c++;
                }
                num /= 10;
            }
        }

        return c;
        
    }
}