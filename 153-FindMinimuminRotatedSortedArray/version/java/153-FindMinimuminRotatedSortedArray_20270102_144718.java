// Last updated: 1/2/2027, 2:47:18 PM
1class Solution {
2    public int findMin(int[] nums) {
3        int n = nums.length;
4        int lo = 0, hi = n-1;
5
6        while(lo<hi){
7            int mid = lo + (hi-lo)/2;
8            if(nums[mid]>nums[hi]){
9                lo = mid + 1;
10            }
11            else{
12                hi = mid;
13            }
14        }
15
16        return nums[lo];
17    }
18}