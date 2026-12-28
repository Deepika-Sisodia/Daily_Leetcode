// Last updated: 12/28/2026, 3:15:28 PM
class Solution {
    public int maximumLengthSubstring(String s) {
        int n = s.length();
        int max = 0;


        for(int i=0; i<n; i++){
            int[] freq = new int[26];
            for(int j=i; j<n; j++){
                int val = s.charAt(j)-'a';
                freq[val]++;
                if(freq[val]>2){
                    break;
                }

                max = Math.max(j-i+1, max);
            }
        }

        return max;
    }
}