// Last updated: 12/28/2026, 3:13:33 PM
class Solution {
    public boolean checkDivisibility(int n) {
        int mul = 1;
        int sum = 0;
        int temp = n;

        while(n>0){
            int rem = n%10;
            sum += rem;
            mul *= rem;
            n/=10;
        }

        int div = sum+mul;

        return temp%div==0;
    }
}