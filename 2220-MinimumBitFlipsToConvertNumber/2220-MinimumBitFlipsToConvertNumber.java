// Last updated: 12/28/2026, 3:17:56 PM
class Solution {
    public int minBitFlips(int start, int goal) {
        int n = (start ^ goal);

        int cnt = 0;
        while(n!=0){
            cnt++;
            n = (n & n-1);
        }

        return cnt;
    }
}