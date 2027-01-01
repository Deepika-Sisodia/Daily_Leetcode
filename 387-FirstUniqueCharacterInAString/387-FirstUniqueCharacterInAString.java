// Last updated: 1/1/2027, 7:52:42 PM
class Solution {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];
        for(int i=0; i<s.length(); i++){
            int ch = s.charAt(i)-'a';
            freq[ch]++;
        }

        for(int i=0; i<s.length(); i++){
            int ch = s.charAt(i)-'a';
            if(freq[ch]==1){
                return i;
            }
        }

        return -1;
    }
}