// Last updated: 12/28/2026, 9:35:04 PM
1class Solution {
2    public int trap(int[] height) {
3        int n = height.length;
4        int[] left = new int[n];
5        int[] right = new int[n];
6
7        left[0] = height[0];
8
9        for(int i=1; i<n; i++){
10            left[i] = Math.max(left[i-1], height[i]);
11        }
12
13        right[n-1] = height[n-1];
14
15        for(int i=n-2; i>=0; i--){
16            right[i] = Math.max(right[i+1], height[i]);
17        }   
18
19        int ans = 0;
20
21        for(int i=0; i<n; i++){
22            int val = Math.min(left[i],right[i]);
23
24            ans += val - height[i];
25        }     
26
27        return ans;
28    }
29}