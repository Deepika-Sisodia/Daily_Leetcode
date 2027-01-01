// Last updated: 1/1/2027, 7:45:32 PM
class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        int n = arr.length;

        for(int i=1; i<n; i+=2){
            int ch = arr[i-1];
            int digit = arr[i]-'0';

            arr[i] = (char) (ch + digit);
        }

        return new String(arr);
    }
}