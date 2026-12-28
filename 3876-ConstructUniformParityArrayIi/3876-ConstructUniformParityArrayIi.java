// Last updated: 12/28/2026, 3:11:58 PM
class Solution {
    public boolean uniformArray(int[] nums1) {
        int min = Integer.MAX_VALUE;

        for(int i: nums1){
            if(i%2!=0 && min>i){
                min = i;
            }
        }

        if(min==Integer.MAX_VALUE) return true;

        boolean t1=true, t2=true;

        for(int i: nums1){
            if(i%2==0 && i<=min){
                t1 = false;
            }
            if(i%2!=0 && i<=min){
                t2 = false;
            }
        }

        if(t1 || t2) return true;

        return false;
    }
}