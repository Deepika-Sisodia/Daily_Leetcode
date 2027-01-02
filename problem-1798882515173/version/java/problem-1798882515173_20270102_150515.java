// Last updated: 1/2/2027, 3:05:15 PM
1class Solution {
2    public int search(int[] nums, int target) {
3        int lo = 0;
4        int hi = nums.length-1;
5        while(lo<=hi){
6            int mid = lo + (hi-lo)/2;
7
8            if(nums[mid]==target){
9                return mid;
10            }
11
12            // left part is sorted
13            if(nums[mid]>=nums[lo]){
14                // target exists here
15                if(nums[lo]<=target && target<nums[mid]){
16                    hi = mid - 1;
17                }
18                else{
19                    lo = mid + 1;
20                }
21            }
22            else{
23                // right is sorted and exists here
24                if(nums[mid]<target && target<=nums[hi]){
25                    lo = mid + 1;
26                }
27                else{
28                    hi = mid - 1;
29                }
30            }
31        }
32
33        return -1;
34    }
35}