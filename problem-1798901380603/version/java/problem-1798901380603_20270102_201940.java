// Last updated: 1/2/2027, 8:19:40 PM
1class Solution {
2    public int longestValidSubarray(int[] nums) {
3        int n = nums.length;
4        int maxLen = 0;
5
6        for(int i=0; i<n; i++){
7            long sum = 0;
8            Set<Integer> set = new HashSet<>();
9            for(int j=i; j<n; j++){
10                sum += nums[j];
11                set.add(nums[j]);
12                
13                int len = j-i+1;
14
15                if(sum % len == 0){
16                    long avg = sum / len;
17
18                    if(!set.contains((int) avg)){
19                        maxLen = Math.max(maxLen, len);
20                    }
21                }
22            }
23        }
24
25        return maxLen;
26    }
27}