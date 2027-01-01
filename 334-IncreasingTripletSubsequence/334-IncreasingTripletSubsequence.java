// Last updated: 1/1/2027, 7:53:39 PM
class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;

        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for(int i : nums){
            if(min>=i){
                min = i;
            }
            else if(secondMin>=i){
                secondMin = i;
            }
            else{
                return true;
            }
        }

        return false;
    }
}