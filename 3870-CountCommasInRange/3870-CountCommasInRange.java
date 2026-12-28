// Last updated: 12/28/2026, 3:12:11 PM
class Solution {
    public int countCommas(int n) {
        if(n<1000) return 0;

        return n-1000+1;
    }
}