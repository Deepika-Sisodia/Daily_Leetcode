// Last updated: 1/2/2027, 8:09:42 PM
1class Solution {
2    public int scoresSum(int[] nums) {
3        int ans = 0;
4        int n = nums.length;
5
6        for(int i=0; i<n; i++){
7            int[] arr = new int[10];
8            int curr = nums[i];
9            int score = 0;
10
11            while(curr>0){
12                int val = curr % 10;
13                arr[val]++;
14                curr /= 10;
15            }
16
17            for(int j=0; j<10; j++){
18                if(arr[j]>1){
19                    score += j*arr[j];
20                }
21            }
22
23            ans += score;
24        }
25
26        return ans;
27    }
28}