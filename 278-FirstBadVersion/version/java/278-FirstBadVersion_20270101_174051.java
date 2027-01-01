// Last updated: 1/1/2027, 5:40:51 PM
1/* The isBadVersion API is defined in the parent class VersionControl.
2      boolean isBadVersion(int version); */
3
4public class Solution extends VersionControl {
5    public int firstBadVersion(int n) {
6        int lo = 0, hi = n;
7        int ans = 0;
8
9        while(lo<=hi){
10            int mid = lo + (hi-lo)/2;
11
12            if(isBadVersion(mid)){
13                ans = mid;
14                hi = mid - 1;
15            }
16            else{
17                lo = mid + 1;
18            }
19        }
20
21        return ans;
22    }
23}