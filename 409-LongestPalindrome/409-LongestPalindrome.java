// Last updated: 1/1/2027, 7:52:13 PM
class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[128];

        for(char ch : s.toCharArray()){
            freq[ch]++;
        }

        int len = 0;
        boolean hasOdd = false;
        for(int i=0; i<128; i++){
            if(freq[i]%2==0){
                len += freq[i];
            }
            else{
                len += freq[i]-1;
                hasOdd = true;
            }
        }

        if(hasOdd) len++;

        return len;
    }
}