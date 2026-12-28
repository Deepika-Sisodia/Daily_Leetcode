// Last updated: 12/28/2026, 3:13:21 PM
class Solution {
    public long perfectPairs(int[] nums) {
        int n = nums.length;
        long count = 0;
        int i = 0;

        for(int k=0; k<n; k++){
            nums[k] = Math.abs(nums[k]);
        }

        Arrays.sort(nums);
        
        while(i<n){
            int A = nums[i];
            int lo = i+1, hi = n-1, best = i;
            
            while(lo<=hi){
                int mid = lo + (hi-lo)/2;
                if(nums[mid]<=2*A){
                    best = mid;
                    lo = mid+1;
                }
                else{
                    hi = mid-1;
                }
            }
            count = count + (best-i);
            i++;
               
        }

        return count;
        
    }
}