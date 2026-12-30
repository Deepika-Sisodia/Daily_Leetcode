// Last updated: 12/30/2026, 11:30:31 AM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        int n = arr.length;
4
5        HashMap<String, Integer> map = new HashMap<>();
6
7        for(String s : arr){
8            map.put(s, map.getOrDefault(s,0)+1);
9        }
10
11        for(String s : arr){
12            if(map.get(s)==1){
13                k--;
14
15                if(k==0){
16                    return s;
17                }
18            }
19        }
20
21        return "";
22    }
23}