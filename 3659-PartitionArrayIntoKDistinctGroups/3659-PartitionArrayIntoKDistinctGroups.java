// Last updated: 12/28/2026, 3:13:18 PM
class Solution {
    public boolean partitionArray(int[] nums, int k) {
        int n = nums.length;
        int[] freq = new int[100001];
        if(n%k != 0){
            return false;
        }

        int groups = n/k;
        for(int num: nums){
            freq[num]++;
            if(freq[num]>groups){
                return false;
            }
        }

        return true;
    }
}