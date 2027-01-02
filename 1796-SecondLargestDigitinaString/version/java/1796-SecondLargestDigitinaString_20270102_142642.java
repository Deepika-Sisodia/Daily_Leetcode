// Last updated: 1/2/2027, 2:26:42 PM
1class Solution {
2    public int secondHighest(String s) {
3        int max = -1;
4        int smax = -1;
5        int n = s.length();
6
7        for(int i=0; i<n; i++){
8            char ch = s.charAt(i);
9            if(!Character.isLetter(ch)){
10                int val = ch - '0';
11
12                if(max<val){
13                    smax = max;
14                    max = val;
15                }
16                else if(smax<val && max != val){
17                    smax = val;
18                }
19            }
20        }
21
22        return smax;
23    }
24}