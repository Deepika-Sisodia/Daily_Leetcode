// Last updated: 1/1/2027, 7:54:48 PM
class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int lo = 0;
        int hi = n;
        int ans = 1;
        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(istrue(citations,mid)){
                ans = mid;
                lo = mid+1;
            }
            else{
                hi = mid-1;
            }
        }

        return ans;
    }

    public static boolean istrue(int[] arr, int target){
        int h = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>=target){
                h++;
            }
        }

        return h>=target;
    }
}