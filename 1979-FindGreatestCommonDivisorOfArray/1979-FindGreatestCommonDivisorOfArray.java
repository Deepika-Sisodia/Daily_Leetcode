// Last updated: 12/28/2026, 3:19:12 PM
class Solution {
    public int findGCD(int[] nums) {
        int min = 1000;
        int max = 1;

        for(int i=0; i<nums.length; i++){
            min = Math.min(min, nums[i]);
            max = Math.max(max, nums[i]);
        }

        return gcd(min, max);
    }

    public int gcd(int a, int b){
        if(b==0) return a;

        return gcd(b, a%b);
    }
}