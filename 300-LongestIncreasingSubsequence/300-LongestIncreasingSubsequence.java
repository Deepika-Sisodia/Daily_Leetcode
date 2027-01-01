// Last updated: 1/1/2027, 7:54:22 PM
class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] lis = new int[nums.length];
        lis[0] = nums[0];
        int len = 1;
        for(int i=1; i<nums.length; i++){
            if(nums[i]>lis[len-1]){
                lis[len] = nums[i];
                len++;
            }
            else{
                int idx = BS(lis,0,len-1,nums[i]);
                lis[idx] = nums[i];
            }
        }

        return len;
    }

    public int BS(int[] arr, int l, int r, int target){
        int ans = 0;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(arr[mid]>=target){
                ans = mid;
                r = mid-1;
            }
            else{
                l = mid+1;
            }
        }

        return ans;
    }
}