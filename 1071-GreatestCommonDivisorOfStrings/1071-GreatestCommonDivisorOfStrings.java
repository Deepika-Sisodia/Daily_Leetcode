// Last updated: 12/28/2026, 3:25:42 PM
class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1 + str2).equals(str2+str1)) return "";

        int val = gcd(str1.length(), str2.length());
        return str2.substring(0,val);
    }

    public static int gcd(int x, int y){
        if(y==0) return x;
        else return gcd(y,x%y);
    }
}