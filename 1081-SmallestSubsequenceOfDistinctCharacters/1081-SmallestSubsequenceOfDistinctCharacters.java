// Last updated: 12/28/2026, 3:25:33 PM
class Solution {
    public String smallestSubsequence(String s) {
        int[] freq = new int[26];
        boolean[] used = new boolean[26];
        Stack<Character> st = new Stack<>();

        for(char ch: s.toCharArray()){
            freq[ch-'a']++;
        }
        for(char ch: s.toCharArray()){
            int idx = ch-'a';
            freq[idx]--;

            if(used[idx]){
                continue;
            }

            while(!st.isEmpty() && st.peek()>ch && freq[st.peek()-'a']>0){
                used[st.pop()-'a'] = false;
            }

            st.push(ch);
            used[idx] = true;
        }

        StringBuilder sb = new StringBuilder();
        for(char ch: st){
            sb.append(ch);
        }

        return sb.toString();
    }
}