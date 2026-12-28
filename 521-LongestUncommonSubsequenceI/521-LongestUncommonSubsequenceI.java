// Last updated: 12/28/2026, 3:32:49 PM
class Solution {
    public int findLUSlength(String a, String b) {
        if(a.equals(b)) return -1;

        return Math.max(a.length(), b.length());
    }
}