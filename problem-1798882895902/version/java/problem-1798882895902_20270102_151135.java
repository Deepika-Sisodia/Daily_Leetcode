// Last updated: 1/2/2027, 3:11:35 PM
1class Solution {
2    public boolean search(int[] nums, int target) {
3        int lo = 0;
4        int hi = nums.length-1;
5        while(lo<=hi){
6            int mid = lo + (hi-lo)/2;
7
8            if(nums[mid]==target){
9                return true;
10            }
11
12            if(nums[lo]==nums[mid] && nums[mid]==nums[hi]){
13                lo++;
14                hi--;
15            }
16            
17            // left part is sorted
18            else if(nums[mid]>=nums[lo]){
19                // target exists here
20                if(nums[lo]<=target && target<nums[mid]){
21                    hi = mid - 1;
22                }
23                else{
24                    lo = mid + 1;
25                }
26            }
27            else{
28                // right is sorted and exists here
29                if(nums[mid]<target && target<=nums[hi]){
30                    lo = mid + 1;
31                }
32                else{
33                    hi = mid - 1;
34                }
35            }
36        }
37
38        return false;
39        
40    }
41}