// Last updated: 1/1/2027, 7:55:04 PM
class Solution {
    public int[] singleNumber(int[] nums) {
        int n = nums.length;
        int XOR = 0;

        for(int i=0; i<n; i++){
            XOR = XOR ^ nums[i];
        }

        int rightmost = (XOR & XOR-1) ^ XOR;
        int b1 = 0, b2 = 0;
        for(int i=0; i<n; i++){
            if((nums[i] & rightmost) != 0){
                b1 = b1 ^ nums[i];
            }
            else{
                b2 = b2 ^ nums[i];
            }
        }

        return new int[]{b1,b2};
    }
}