// Last updated: 12/28/2026, 3:14:53 PM
class Solution {
    public int smallestNumber(int n, int t) {
        while(true){
            if(multiple(n) % t == 0){
                return n;
            }
            n++;
        }
    }

    public int multiple(int temp){
        int mul = 1;
        while(temp>0){
            int rem = temp%10;
            mul *= rem;
            temp /= 10;
        }
        return mul;
    }
}