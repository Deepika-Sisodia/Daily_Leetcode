// Last updated: 12/28/2026, 3:12:36 PM
class Solution {
    public long sumAndMultiply(int n) {
        int sum = 0;
        int mul = 1;
        int num = 0;

        while(n>0){
            int rem = n%10;
            if(rem != 0){
                sum += rem;
                num = num + rem*mul;
                mul *= 10;
            }
            n /= 10;
        }

        return (long) sum*num;
    }
}