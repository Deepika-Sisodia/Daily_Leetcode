// Last updated: 1/1/2027, 5:45:41 PM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        int n = words.length;
4        String curr = "";
5
6        for(int i=0; i<n; i++){
7            curr += words[i];
8            if(s.equals(curr)){
9                return true;
10            }
11        }
12
13        return false;
14    }
15}