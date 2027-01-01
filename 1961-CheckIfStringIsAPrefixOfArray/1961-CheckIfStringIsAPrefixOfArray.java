// Last updated: 1/1/2027, 7:45:17 PM
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<n; i++){
            sb.append(words[i]);

            if(sb.length() > s.length()) return false;
            if(sb.length() == s.length() && sb.toString().equals(s)) return true;
        }

        return false;
    }
}