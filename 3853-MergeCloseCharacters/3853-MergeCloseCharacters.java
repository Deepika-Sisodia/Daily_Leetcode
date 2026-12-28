// Last updated: 12/28/2026, 3:13:05 PM
class Solution {
    public String mergeCharacters(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int[] last = new int[26];
        Arrays.fill(last,-1);

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            int idx = ch-'a';
            
            if(last[idx] != -1 && sb.length()-last[idx]<=k){
                continue;
            }

            sb.append(ch);
            last[idx] = sb.length()-1;
        }

        return sb.toString();
    }
}