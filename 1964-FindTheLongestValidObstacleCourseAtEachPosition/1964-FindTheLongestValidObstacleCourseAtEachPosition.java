// Last updated: 12/28/2026, 3:19:20 PM
class Solution {
    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {
        int n = obstacles.length;
        int[] ans = new int[n];
        int[] lis = new int[n];
        int len = 0;
        for(int i=0; i<n; i++){
            int idx = upper(lis, len, obstacles[i]);
            lis[idx] = obstacles[i];
            if(idx == len){
                len++;
            }

            ans[i] = idx+1;
        }

        return ans;
    }
    public int upper(int[] arr, int i, int target){
        int l=0, h=i;
        while(l<h){
            int mid = l+(h-l)/2;
            if(arr[mid]<=target){
                l = mid+1;
            }
            else{
                h = mid;
            }
        }

        return l;
    }
}