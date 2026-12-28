// Last updated: 12/28/2026, 3:11:21 PM
class Solution {
    public boolean consecutiveSetBits(int n) {
        int count = 0;
        int prev = 0;
        while(n>0){
            int rem = n%2;
            if(rem == 1 && prev == 1){
                count++;
                if(count > 1){
                    return false;
                }
            }
            prev = rem;
            n /= 2;
        }

        return count == 1;
    }
}