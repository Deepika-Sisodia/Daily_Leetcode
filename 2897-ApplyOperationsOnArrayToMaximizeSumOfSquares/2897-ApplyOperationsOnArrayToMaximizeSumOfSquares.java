// Last updated: 12/28/2026, 3:15:58 PM
class Solution {
    public int maxSum(List<Integer> nums, int k) {
        int[] bit = new int[32];
        
        for(int num : nums){
            for(int b=0; b<32; b++){
                if((num & (1<<b)) != 0){
                    bit[b]++;
                }
            }
        }

        long ans = 0;
        long MOD = 1_000_000_007L;

        while(k-->0){
            long curr = 0;

            for(int b=31; b>=0; b--){
                if(bit[b]>0){
                    curr |= (1L<<b);
                    bit[b]--;
                }
            }

            ans = (ans + curr*curr) % MOD;
        }

        return (int) ans;
    }
}