// Last updated: 12/28/2026, 3:17:24 PM
class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        long ops = (long) k1+k2;
        int[] diff = new int[n];
        int max = 0;

        long total = 0;

        for(int i=0; i<n; i++){
            diff[i] = Math.abs(nums1[i]-nums2[i]);
            max = Math.max(max,diff[i]);
            total += diff[i];
        }

        if(ops >= total) return 0;
        int low = 0, high = max;

        while(low<high){
            int mid = low + (high-low)/2;
            long need = 0;

            for(int d : diff){
                if(d>mid){
                    need += d - mid;
                }
            }

            if(need <= ops){
                high = mid;
            }
            else{
                low = mid + 1;
            }
        }

        long ans = 0;
        long used = 0;

        for(int d: diff){
            if(d>low){
                used += d-low;
                d = low;
            }
            ans += (long) d*d;
        }

        long remaining = ops - used;

        for(int i=0; i<n && remaining > 0; i++){
            if(diff[i] >= low && diff[i]>0){
                ans -= (long) low*low;
                ans += (long) (low-1)*(low-1);
                remaining--;
            }
        }

        return ans;
    }
}