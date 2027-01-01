// Last updated: 1/1/2027, 5:49:54 PM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        int n = words.length;
4        StringBuilder sb = new StringBuilder();
5
6        for(int i=0; i<n; i++){
7            sb.append(words[i]);
8
9            if(sb.length() > s.length()) return false;
10            if(sb.length() == s.length() && sb.toString().equals(s)) return true;
11        }
12
13        return false;
14    }
15}