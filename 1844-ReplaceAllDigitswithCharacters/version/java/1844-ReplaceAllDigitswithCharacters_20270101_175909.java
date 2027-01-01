// Last updated: 1/1/2027, 5:59:09 PM
1class Solution {
2    public String replaceDigits(String s) {
3        char[] arr = s.toCharArray();
4
5        int n = arr.length;
6
7        for(int i=1; i<n; i+=2){
8            int ch = arr[i-1];
9            int digit = arr[i]-'0';
10
11            arr[i] = (char) (ch + digit);
12        }
13
14        return new String(arr);
15    }
16}