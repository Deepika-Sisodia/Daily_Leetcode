// Last updated: 12/28/2026, 3:14:38 PM
class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for(int i=0; i<n; i++){
            int prod = 1;
            int lcm = 1;
            int g = 0;

            for(int j=i; j<n; j++){
                prod *= nums[j];
                g = gcd(g, nums[j]);
                lcm = (lcm / gcd((int)lcm, nums[j])) * nums[j];

                if(prod == lcm*g){
                    ans = Math.max(ans, j-i+1);
                }
            }
        }

        return ans;
    }

    public int gcd(int a, int b){
        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }

        return a;
    }
}