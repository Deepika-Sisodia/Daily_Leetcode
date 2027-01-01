// Last updated: 1/1/2027, 7:52:31 PM
class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n>m) return false;

        if(n==0 || m==0) return true;

        int i=0, j=0;

        while(i<n && j<m){
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            j++;
        }

        return i==n ? true : false;
    }
}