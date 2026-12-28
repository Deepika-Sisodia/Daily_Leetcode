// Last updated: 12/28/2026, 3:16:03 PM
class Solution {
    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        List<String> res = new ArrayList<>();
        int prev = -1;
        int n = words.length;

        for(int i=0; i<n; i++){
            if(prev==-1 || groups[i]!=prev){
                res.add(words[i]);
                prev = groups[i];
            }
        }

        return res;
    }
}