// Last updated: 12/28/2026, 3:11:06 PM
class Solution {
    public long findPermutationDifference(String s, String t) {
        ArrayList<Integer>[] ll = new ArrayList[26];

        for(int i=0; i<26; i++){
            ll[i] = new ArrayList<>();
        }

        for(int i=0; i<s.length(); i++){
            ll[s.charAt(i)-'a'].add(i);
        }

        int[] count = new int[26];
        long ans = 0;

        for(int i=0; i<t.length(); i++){
            int ch = t.charAt(i)-'a';
            int j = ll[ch].get(count[ch]++);
            ans += Math.abs(i-j);
        }

        return ans;
    }
}