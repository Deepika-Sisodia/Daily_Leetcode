// Last updated: 12/28/2026, 3:14:55 PM
class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;

        int start = 10;
        boolean alice = true;

        while(n>=start){
            n -= start;
            start--;
            alice = !alice;
        }

        return !alice;
    }
}