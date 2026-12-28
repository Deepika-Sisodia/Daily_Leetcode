// Last updated: 12/28/2026, 3:11:41 PM
class Solution {
    public int mirrorFrequency(String s) {
        int[] letters = new int[26];
        int[] digit = new int[10];
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                digit[ch-'0']++;
            }
            else{
                letters[ch-'a']++;
            }
        }
        int ans = 0;

        for(int i=0; i<26; i++){
            int j = 25-i;
            if(i>j) break;
            if(i==j) continue;
            ans += Math.abs(letters[i]-letters[j]);
        }

        for(int i=0; i<10; i++){
            int j = 9-i;
            if(i>j) break;
            if(i==j) continue;
            ans += Math.abs(digit[i]-digit[j]);
        }

        return ans;
    }

}