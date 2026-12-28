// Last updated: 12/28/2026, 3:19:07 PM
class Solution {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long result = 0;
        long lo = -10000000000L;
        long hi = 10000000000L;
        
        while(lo<=hi){
            long midProd = lo+(hi-lo)/2;

            long countSmallest = findCountSmallest(nums1,nums2,midProd);
            if(countSmallest>=k){
                result = midProd;
                hi = midProd-1;
            }
            else{
                lo = midProd+1;
            }
        }
        return result;
    }

    public long findCountSmallest(int[] nums1, int[] nums2, long midProd){
        long productCount = 0;
        int n = nums2.length;
        for(int i=0; i<nums1.length; i++){
            if(nums1[i]==0){
                if(midProd>=0){
                    productCount+=n;
                }
            }
            else if(nums1[i]>0){
                int lo = 0;
                int hi = n-1;
                int m = -1;
                while(lo<=hi){
                    int mid = lo+(hi-lo)/2;
                    long prod = (long) nums1[i]*nums2[mid];
                    if(prod<=midProd){
                        m = mid;
                        lo = mid+1;
                    }
                    else{
                        hi = mid-1;
                    }
                }
                productCount += (m+1);
            }
            else{
                int lo = 0;
                int hi = n-1;
                int m = n;
                while(lo<=hi){
                    int mid = lo+(hi-lo)/2;
                    long prod = (long) nums1[i]*nums2[mid];
                    if(prod<=midProd){
                        m = mid;
                        hi = mid-1;
                    }
                    else{
                        lo = mid+1;
                    }
                }
                productCount += (n-m);
            }
        }
        return productCount;
    }
}